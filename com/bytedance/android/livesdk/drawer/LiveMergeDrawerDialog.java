package com.bytedance.android.livesdk.drawer;

import X.C04YG;
import X.C06WE;
import X.C06WP;
import X.C0B38;
import X.C1574705zK;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C275840Akl;
import X.C285810B2a;
import X.InterfaceC1162204Zt;
import Y.ACListenerS41S0100000_3;
import Y.ASListenerS2S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.BaseDialogFragment;
import com.bytedance.android.live.ui.CenterScrollLayoutManager;
import com.bytedance.android.live.ui.FadingEdgeRecyclerview;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.drawer.LiveMergeDrawerDialog;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.overscroll.RecycleVerticalOverScrollBounceEffectDecorator;
import com.bytedance.android.livesdk.overscroll.adapters.RecyclerViewOverScrollDecorAdapter;
import com.bytedance.android.livesdk.viewmodel.DrawCleanScreenViewModel;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.VerticalTypeInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class LiveMergeDrawerDialog extends BaseDialogFragment {
    public static final C0B38 Companion = new Object() { // from class: X.0B38
    };
    public DataCenter dataCenter;
    public boolean isBackToFeed;
    public ImageView mBackToFeed;
    public TextView mBigTitle;
    public final float mDialogWidth = 112.0f;
    public DrawCleanScreenViewModel mDrawCleanScreenViewModel;
    public C285810B2a mListAdapter;
    public C275840Akl mMergeDrawerViewModel;
    public FadingEdgeRecyclerview mRecyclerView;
    public Room mRoom;
    public View mRootView;

    @Override // com.bytedance.android.live.core.widget.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        C275840Akl c275840Akl = this.mMergeDrawerViewModel;
        if (c275840Akl != null) {
            c275840Akl.n = false;
            c275840Akl.d = false;
        }
        if (!this.isBackToFeed || !C1574705zK.LIZ.getValue().booleanValue()) {
            DrawCleanScreenViewModel drawCleanScreenViewModel = this.mDrawCleanScreenViewModel;
            if (drawCleanScreenViewModel != null) {
                drawCleanScreenViewModel.al1();
            }
            this.isBackToFeed = false;
        }
        C285810B2a c285810B2a = this.mListAdapter;
        if (c285810B2a != null) {
            ((ArrayList) c285810B2a.d).clear();
            c285810B2a.a.clearOnScrollListeners();
        }
    }

    public final void mobAggregateClick() {
        String str;
        String str2;
        String idString;
        String idStr;
        String str3;
        String string;
        String requestId;
        User owner;
        Map<String, String> map;
        Map<String, String> map2;
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        String str4 = "";
        if (filter == null || (map2 = filter.getMap()) == null || (str = map2.get("enter_from_merge")) == null) {
            str = "";
        }
        if (filter == null || (map = filter.getMap()) == null || (str2 = map.get("enter_method")) == null) {
            str2 = "";
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map3 = new HashMap();
        Room room = this.mRoom;
        if (room == null || (owner = room.getOwner()) == null || (idString = owner.getIdString()) == null) {
            idString = "";
        }
        map3.put("anchor_id", idString);
        C275840Akl c275840Akl = this.mMergeDrawerViewModel;
        if (c275840Akl != null && c275840Akl.f) {
            map3.put("entrance", "similar_live");
        }
        Room room2 = this.mRoom;
        if (room2 == null || (idStr = room2.getIdStr()) == null) {
            idStr = "";
        }
        map3.put("room_id", idStr);
        map3.put("enter_from_merge", str);
        map3.put("enter_method", str2);
        C275840Akl c275840Akl2 = this.mMergeDrawerViewModel;
        if (c275840Akl2 != null && c275840Akl2.n) {
            str3 = "click";
        } else {
            str3 = "pull";
        }
        map3.put("action_type", str3);
        Room room3 = this.mRoom;
        if (room3 != null && (requestId = room3.getRequestId()) != null) {
            str4 = requestId;
        }
        map3.put("request_id", str4);
        Room room4 = this.mRoom;
        if (room4 == null || (string = room4.getLog_pb()) == null) {
            string = map3.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        map3.put("log_pb", string);
        iLiveLoggerLIZLLL.sendLog("livesdk_aggregate_bar_click", map3, new Object[0]);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.width = C1621630sBy.LIZJ(this.mDialogWidth);
                attributes.height = -1;
                attributes.gravity = 5;
            }
            if (window != null) {
                window.setAttributes(attributes);
            }
        }
    }

    @Override // com.bytedance.android.live.core.widget.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Room value;
        NextLiveData nextLiveData;
        InterfaceC1162204Zt<Room> room;
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f120c0f);
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        this.mRoom = value;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.mMergeDrawerViewModel = (C275840Akl) ViewModelProviders.of(activity).get(C275840Akl.class);
            this.mDrawCleanScreenViewModel = (DrawCleanScreenViewModel) ViewModelProviders.of(activity).get(DrawCleanScreenViewModel.class);
            C275840Akl c275840Akl = this.mMergeDrawerViewModel;
            if (c275840Akl != null && (nextLiveData = c275840Akl.c) != null) {
                nextLiveData.observe(activity, new Observer() { // from class: X.0Atp
                    /* JADX WARN: Removed duplicated region for block: B:37:0x00ec  */
                    @Override // androidx.lifecycle.Observer
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onChanged(java.lang.Object r14) {
                        /*
                            Method dump skipped, instructions count: 388
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C281460Atp.onChanged(java.lang.Object):void");
                    }
                });
            }
        }
    }

    @Override // com.bytedance.android.live.core.widget.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        FadingEdgeRecyclerview fadingEdgeRecyclerview;
        TextView textView;
        ImageView imageView;
        VerticalTypeInfo verticalTypeInfo;
        NextLiveData nextLiveData;
        FadingEdgeRecyclerview fadingEdgeRecyclerview2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = this.mRootView;
        String str = null;
        if (view2 != null) {
            fadingEdgeRecyclerview = (FadingEdgeRecyclerview) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.qsf);
        } else {
            fadingEdgeRecyclerview = null;
        }
        this.mRecyclerView = fadingEdgeRecyclerview;
        View view3 = this.mRootView;
        if (view3 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.qr__res_0x7f0a6f36);
        } else {
            textView = null;
        }
        this.mBigTitle = textView;
        View view4 = this.mRootView;
        if (view4 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.qr_);
        } else {
            imageView = null;
        }
        this.mBackToFeed = imageView;
        Context context = getContext();
        if (context != null && (fadingEdgeRecyclerview2 = this.mRecyclerView) != null) {
            CenterScrollLayoutManager centerScrollLayoutManager = new CenterScrollLayoutManager(context);
            centerScrollLayoutManager.setOrientation(1);
            this.mListAdapter = new C285810B2a(fadingEdgeRecyclerview2, centerScrollLayoutManager, this.mMergeDrawerViewModel);
            fadingEdgeRecyclerview2.setLayoutManager(centerScrollLayoutManager);
            fadingEdgeRecyclerview2.setAdapter(this.mListAdapter);
            fadingEdgeRecyclerview2.setHasFixedSize(true);
            if (fadingEdgeRecyclerview2.a == null) {
                fadingEdgeRecyclerview2.a = new RecycleVerticalOverScrollBounceEffectDecorator(new RecyclerViewOverScrollDecorAdapter(fadingEdgeRecyclerview2));
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(fadingEdgeRecyclerview2, null);
            }
            TimonTransmit.android_view_View_post(fadingEdgeRecyclerview2, new Runnable() { // from class: X.0Atr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int height;
                    LiveMergeDrawerDialog liveMergeDrawerDialog = this.a;
                    C285810B2a c285810B2a = liveMergeDrawerDialog.mListAdapter;
                    if (c285810B2a != null) {
                        FadingEdgeRecyclerview fadingEdgeRecyclerview3 = liveMergeDrawerDialog.mRecyclerView;
                        if (fadingEdgeRecyclerview3 != null) {
                            height = fadingEdgeRecyclerview3.getHeight();
                        } else {
                            height = 0;
                        }
                        c285810B2a.h = height;
                    }
                }
            });
        }
        C285810B2a c285810B2a = this.mListAdapter;
        if (c285810B2a != null) {
            c285810B2a.a.addOnScrollListener(new ASListenerS2S0100000_6(c285810B2a, 17));
        }
        C275840Akl c275840Akl = this.mMergeDrawerViewModel;
        if (c275840Akl != null && (nextLiveData = c275840Akl.a) != null) {
            nextLiveData.setValue(Boolean.FALSE);
        }
        C275840Akl c275840Akl2 = this.mMergeDrawerViewModel;
        if (c275840Akl2 != null) {
            c275840Akl2.d = true;
        }
        C06WE.LIZ.LIZIZ(new C06WP(this.mDrawCleanScreenViewModel));
        DrawCleanScreenViewModel drawCleanScreenViewModel = this.mDrawCleanScreenViewModel;
        if (drawCleanScreenViewModel != null) {
            drawCleanScreenViewModel.bl1();
        }
        mobAggregateClick();
        TextView textView2 = this.mBigTitle;
        if (textView2 != null) {
            Room room = this.mRoom;
            if (room != null && (verticalTypeInfo = room.mVerticalTypeInfo) != null) {
                str = verticalTypeInfo.name;
            }
            textView2.setText(str);
        }
        ALogger.i(C06WE.LJIIL, "addClearAssistant LiveMergeDrawerDialog #onViewCreated方法 100");
        ImageView imageView2 = this.mBackToFeed;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        ImageView imageView3 = this.mBackToFeed;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS41S0100000_3(this, 179));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a28, viewGroup, false);
        this.mRootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
