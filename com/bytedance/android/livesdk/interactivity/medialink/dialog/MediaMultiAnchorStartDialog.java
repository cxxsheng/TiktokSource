package com.bytedance.android.livesdk.interactivity.medialink.dialog;

import X.C0BMZ;
import X.C1621630sBy;
import X.C17JI;
import X.C267270ASs;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.AObjectS146S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.interactivity.medialink.dialog.vm.MediaMultiAnchorStartViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MediaMultiAnchorStartDialog extends LiveDialogFragment {
    public static final C0BMZ Companion = new Object() { // from class: X.0BMZ
    };
    public DataCenter dataCenter;
    public String noPreloadReason;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public int ellipsisSepWidth = UtilityKotlinExtentionsKt.LJIIJ(20);
    public int nbspWidth = UtilityKotlinExtentionsKt.LJIIJ(20);
    public final long openPanelTs = System.currentTimeMillis();
    public final String TAG = "MediaMultiAnchorStartDialog";
    public final Lazy viewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 205));

    public final String getTAG() {
        return this.TAG;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final DataCenter getDataCenter() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            return dataCenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
        return null;
    }

    public final MediaMultiAnchorStartViewModel getViewModel() {
        return (MediaMultiAnchorStartViewModel) this.viewModel$delegate.getValue();
    }

    private final void initView() {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.va0);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS40S0100000_2(this, 757));
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.pi2);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS43S0100000_6(this, 273));
        }
    }

    private final void initData() {
        this.nbspWidth = (int) ((TextView) _$_findCachedViewById(R.id.title)).getPaint().measureText(" ");
        this.ellipsisSepWidth = (int) ((TextView) _$_findCachedViewById(R.id.title)).getPaint().measureText("...、");
        updateInviteBtn();
        updateTitle();
        getViewModel().e.observe(this, new AObjectS146S0100000_6(this, 96));
        getViewModel().g.observe(this, new AObjectS146S0100000_6(this, 97));
        C17JI c17ji = getViewModel().b;
        if (c17ji != null) {
            c17ji.LIZJ(4, "show_link_list_dialog");
        }
    }

    public final void updateInviteBtn() {
        boolean zLLILLJJLI;
        MediaMultiAnchorStartViewModel viewModel = getViewModel();
        String uid = C267270ASs.LIZIZ();
        viewModel.getClass();
        Intrinsics.checkNotNullParameter(uid, "uid");
        C17JI c17ji = viewModel.b;
        if (c17ji != null) {
            zLLILLJJLI = c17ji.LLILLJJLI(uid);
        } else {
            zLLILLJJLI = false;
        }
        String string = null;
        if (!zLLILLJJLI) {
            _$_findCachedViewById(R.id.pi2).setBackgroundResource(R.drawable.__res_0x7f086366);
            ((ImageView) _$_findCachedViewById(R.id.mkb)).setVisibility(8);
            TextView textView = (TextView) _$_findCachedViewById(R.id._1lq_res_0x7f0ab397);
            Context context = getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f11a61e);
            }
            textView.setText(string);
            ((TextView) _$_findCachedViewById(R.id._1lq_res_0x7f0ab397)).setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062306));
            return;
        }
        List<User> listYk1 = getViewModel().Yk1();
        if (listYk1 != null && listYk1.size() >= 4) {
            _$_findCachedViewById(R.id.pi2).setBackgroundResource(R.drawable.__res_0x7f086366);
            ((ImageView) _$_findCachedViewById(R.id.mkb)).setVisibility(8);
            TextView textView2 = (TextView) _$_findCachedViewById(R.id._1lq_res_0x7f0ab397);
            Context context2 = getContext();
            if (context2 != null) {
                string = context2.getString(R.string.__res_0x7f11a5e5);
            }
            textView2.setText(string);
            ((TextView) _$_findCachedViewById(R.id._1lq_res_0x7f0ab397)).setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062306));
            return;
        }
        ((ImageView) _$_findCachedViewById(R.id.mkb)).setVisibility(0);
        _$_findCachedViewById(R.id.pi2).setBackgroundResource(R.drawable.__res_0x7f086365);
        TextView textView3 = (TextView) _$_findCachedViewById(R.id._1lq_res_0x7f0ab397);
        Context context3 = getContext();
        if (context3 != null) {
            string = context3.getString(R.string.__res_0x7f11a606);
        }
        textView3.setText(string);
        ((TextView) _$_findCachedViewById(R.id._1lq_res_0x7f0ab397)).setTextColor(-1);
    }

    public final void updateTitle() {
        boolean z;
        float fMeasureText;
        float fMeasureText2;
        float f;
        String nickName;
        String idStr;
        List<User> listYk1 = getViewModel().Yk1();
        ((TextView) _$_findCachedViewById(R.id._0qu_res_0x7f0aae0a)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a5cf));
        int screenWidth = ScreenUtils.getScreenWidth() - UtilityKotlinExtentionsKt.LJIIJ(142);
        ((TextView) _$_findCachedViewById(R.id.title)).setMaxWidth(screenWidth);
        if (listYk1 != null && !listYk1.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        String str = "";
        if (!z) {
            ArrayList arrayList = new ArrayList();
            for (User user : listYk1) {
                User user2 = user;
                UserIdCompat.Companion companion = UserIdCompat.Companion;
                if (user2 != null) {
                    idStr = user2.getIdStr();
                } else {
                    idStr = null;
                }
                if (!companion.compareEqual(idStr, ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr())) {
                    arrayList.add(user);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                User user3 = (User) it.next();
                if (user3 == null || (nickName = user3.getNickName()) == null) {
                    nickName = "";
                }
                arrayList2.add(nickName);
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, "、", null, null, 0, null, null, 62, null);
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a5e7);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            String str2 = String.format(strLJJIII, Arrays.copyOf(new Object[]{strJoinToString$default}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            try {
                fMeasureText = ((TextView) _$_findCachedViewById(R.id.title)).getPaint().measureText(strJoinToString$default);
                fMeasureText2 = ((TextView) _$_findCachedViewById(R.id.title)).getPaint().measureText(str2);
                f = screenWidth;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.med2.di.med37", "utit", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("MultiAnchorPkStartDialogNew--getTitle error", e);
            }
            if (fMeasureText2 > f) {
                float size = (this.ellipsisSepWidth * arrayList2.size()) + (this.nbspWidth * 2);
                float f2 = (f - (fMeasureText2 - fMeasureText)) - size;
                if (f2 > size) {
                    final int size2 = (int) (f2 / (arrayList2.size() * UtilityKotlinExtentionsKt.LJIIJ(13)));
                    String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a5e7);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                    str = String.format(strLJJIII2, Arrays.copyOf(new Object[]{CollectionsKt___CollectionsKt.joinToString$default(arrayList2, "...、", null, "...", 0, null, new Function1<String, CharSequence>() { // from class: com.bytedance.android.livesdk.interactivity.medialink.dialog.MediaMultiAnchorStartDialog.updateTitle.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ CharSequence invoke(String str3) {
                            String it2 = str3;
                            Intrinsics.checkNotNullParameter(it2, "it");
                            int i = size2;
                            if (i > 0 && i <= it2.length()) {
                                String strSubstring = it2.substring(0, size2);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                return strSubstring;
                            }
                            return it2;
                        }
                    }, 26, null)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                }
            } else {
                str = str2;
            }
        }
        ((TextView) _$_findCachedViewById(R.id.title)).setText(str);
    }

    public final void setDataCenter(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<set-?>");
        this.dataCenter = dataCenter;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120b77);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        initData();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3f54, viewGroup, false);
    }
}
