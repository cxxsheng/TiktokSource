package X;

import Y.ACListenerS40S0100000_2;
import Y.ATListenerS455S0200000_36;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.search.impl.search.ui.FixedSizeLinearLayoutManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xcP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1830220xcP extends LinearLayout implements InterfaceC1441200nUx {
    public int a;
    public InterfaceC1830260xcT b;
    public final List<User> c;
    public final View d;
    public final RecyclerView e;
    public final ImageView f;
    public final EditText g;
    public final ImageView h;
    public final C1288704uI i;

    public final InterfaceC1830260xcT getListener() {
        return this.b;
    }

    public final int getSoftInputMode() {
        return this.a;
    }

    @Override // X.InterfaceC1441200nUx
    public final void clearText() {
        this.g.setText("");
    }

    @Override // X.InterfaceC1441200nUx
    public final void reset() {
        this.g.clearFocus();
        C1303204wd.LIZ(getContext(), this.g);
    }

    public final void setListener(InterfaceC1830260xcT interfaceC1830260xcT) {
        this.b = interfaceC1830260xcT;
    }

    public final void setSoftInputMode(int i) {
        this.a = i;
    }

    @Override // X.InterfaceC1441200nUx
    public void setViewListener(InterfaceC1830260xcT listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b = listener;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.sea.im.sea.ui.SearchHeadListView", "com_bytedance_android_live_search_impl_search_ui_SearchHeadListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1441200nUx
    public final void LIZ(final List<? extends User> list) {
        if (list != null && !list.isEmpty()) {
            this.f.setVisibility(8);
        } else {
            this.f.setVisibility(0);
            reset();
        }
        final List<User> list2 = this.c;
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(list2, list) { // from class: X.06ao
            public final List<User> a;
            public final List<User> b;

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                List<User> list3 = this.b;
                if (list3 != null) {
                    return list3.size();
                }
                return 0;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                List<User> list3 = this.a;
                if (list3 != null) {
                    return list3.size();
                }
                return 0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.a = list2;
                this.b = list;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                User user;
                List<User> list3 = this.a;
                User user2 = null;
                if (list3 != null) {
                    user = list3.get(i);
                } else {
                    user = null;
                }
                List<User> list4 = this.b;
                if (list4 != null) {
                    user2 = list4.get(i2);
                }
                return Intrinsics.areEqual(user, user2);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                String idString;
                User user;
                User user2;
                List<User> list3 = this.a;
                String idString2 = null;
                if (list3 != null && (user2 = list3.get(i)) != null) {
                    idString = user2.getIdString();
                } else {
                    idString = null;
                }
                List<User> list4 = this.b;
                if (list4 != null && (user = list4.get(i2)) != null) {
                    idString2 = user.getIdString();
                }
                return Intrinsics.areEqual(idString, idString2);
            }
        });
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        diffResultCalculateDiff.dispatchUpdatesTo(new ListUpdateCallback() { // from class: X.0xcS
            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onInserted(int i, int i2) {
                this.a.i.notifyItemRangeInserted(i, i2);
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onMoved(int i, int i2) {
                this.a.i.notifyItemMoved(i, i2);
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onRemoved(int i, int i2) {
                this.a.i.notifyItemRangeRemoved(i, i2);
                if (i == this.a.i.getItemCount() - 1 && this.a.i.getItemCount() >= 2) {
                    C1288704uI c1288704uI = this.a.i;
                    c1288704uI.notifyItemChanged(c1288704uI.getItemCount() - 2);
                }
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onChanged(int i, int i2, Object obj) {
                this.a.i.notifyItemRangeChanged(i, i2, obj);
            }
        });
        this.e.scrollToPosition(0);
        ((ArrayList) this.c).clear();
        List<User> list3 = this.c;
        if (list != null) {
            ((ArrayList) list3).addAll(list);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1830220xcP(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 48;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d414d, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.d = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._309_res_0x7f0ac2a6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.e = recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ka__res_0x7f0a4648);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.f = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.w8m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        EditText editText = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.g = editText;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.btn_clear);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.h = imageView2;
        C1288704uI c1288704uI = new C1288704uI((LifecycleOwner) context, arrayList, new ALambdaS920S0100000_36(this, 2));
        this.i = c1288704uI;
        int screenWidth = UIUtils.getScreenWidth(context) - ((int) UIUtils.dip2Px(context, 110.0f));
        imageView.setImageResource(R.drawable.__res_0x7f086b7b);
        FixedSizeLinearLayoutManager fixedSizeLinearLayoutManager = new FixedSizeLinearLayoutManager(context);
        fixedSizeLinearLayoutManager.a = screenWidth;
        recyclerView.setLayoutManager(fixedSizeLinearLayoutManager);
        recyclerView.setAdapter(c1288704uI);
        recyclerView.setHorizontalScrollBarEnabled(true);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setScrollBarStyle(a.PARSE_IS_REMOVABLE_PREINSTALLED_APK);
        editText.setOnKeyListener(new View.OnKeyListener() { // from class: X.0xcR
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (i != 66) {
                    if (i == 67 && keyEvent.getAction() == 0) {
                        Editable text = this.a.g.getText();
                        if (text == null || text.length() == 0) {
                            InterfaceC1830260xcT listener = this.a.getListener();
                            if (listener != null) {
                                listener.LIZJ();
                            }
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                this.a.reset();
                return true;
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(editText, new ATListenerS455S0200000_36(context, this, 0));
        editText.addTextChangedListener(new TextWatcher() { // from class: X.0xcQ
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String string;
                if (editable != null) {
                    string = editable.toString();
                } else {
                    string = null;
                }
                InterfaceC1830260xcT listener = this.a.getListener();
                if (listener != null) {
                    listener.LIZ(string);
                }
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
                if (!TextUtils.isEmpty(s) && this.a.h.getVisibility() == 8) {
                    this.a.h.setVisibility(0);
                } else {
                    if (!TextUtils.isEmpty(s) || this.a.h.getVisibility() != 0) {
                        return;
                    }
                    this.a.h.setVisibility(8);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS40S0100000_2(this, 509));
    }
}
