package com.bytedance.android.live.revlink.impl.pk.randompkcheck;

import X.AnonymousClass1768;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486800ogV;
import X.C15979067i;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C176G;
import X.C176L;
import X.C20864516e0;
import X.C20876716fy;
import X.C20901916k2;
import X.C20954316sU;
import X.C20982616x3;
import X.C20985616xX;
import X.C210030170v;
import X.C210031170w;
import X.C21223317um;
import X.C945080aal;
import X.InterfaceC1461790o2A;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import X.InterfaceC20862616dh;
import X.InterfaceC20867216eR;
import X.InterfaceC20946916rI;
import X.InterfaceC20981816wv;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.constants.RandomMatchCheckSource;
import com.bytedance.android.live.revlink.impl.pk.randompkcheck.RandomPKCheckFragment;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class RandomPKCheckFragment extends LiveDialogFragment {
    public static final C176G Companion = new C176G();
    public C20982616x3 autoMatchParams;
    public TextView cancelBtn;
    public TextView confirmBtn;
    public Boolean fromJsb;
    public LinearLayout hintToRuleBtn;
    public RandomMatchCheckSource launchSource;
    public HSImageView noticeImg;
    public TextView noticeText;
    public RandomMatchCheckSource source;
    public String jsbMatchInfo = "";
    public CompositeDisposable cd = new CompositeDisposable();

    @JvmStatic
    public static final RandomPKCheckFragment newInstance(RandomMatchCheckSource randomMatchCheckSource, RandomMatchCheckSource randomMatchCheckSource2, Boolean bool, String str) {
        Companion.getClass();
        return C176G.LIZ(randomMatchCheckSource, randomMatchCheckSource2, bool, str);
    }

    public static final boolean onViewCreated$lambda$4() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/revlink/impl/pk/randompkcheck/RandomPKCheckFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "RandomPKCheckFragment";
    }

    public final C20982616x3 getAutoMatchParams() {
        return this.autoMatchParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCancelBtnClick() {
        logClick("cancel");
        dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.cd.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideKeyBoard() {
        Dialog dialog;
        View currentFocus;
        Dialog dialog2 = getDialog();
        Context context = getContext();
        if (dialog2 != null && context != null && (dialog = getDialog()) != null && (currentFocus = dialog.getCurrentFocus()) != null) {
            Object systemService = context.getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            if (inputMethodManager.isActive()) {
                inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onConfirmeBtnClick() {
        IRoom room;
        String secUid;
        Disposable disposableSubscribe;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.getRoom()) != null) {
            HashMap map = new HashMap();
            map.put("auto_confirm", Boolean.TRUE);
            InterfaceC20981816wv interfaceC20981816wvLIZ = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
            long id = room.getId();
            IBaseUser owner = room.getOwner();
            if (owner != null) {
                secUid = owner.getSecUid();
            } else {
                secUid = null;
            }
            Observable observableLJJIJLIJ = interfaceC20981816wvLIZ.LJJIJLIJ(14, secUid, id, map);
            if (observableLJJIJLIJ != null) {
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Observable observableCompose = observableLJJIJLIJ.compose(new C945080aal());
                if (observableCompose != null && (disposableSubscribe = observableCompose.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 251), 502), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(129), 498))) != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe, this.cd);
                }
            }
            logClick("accept");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onHintToRuleClick() {
        FragmentManager supportFragmentManager;
        dismiss();
        RandomMatchCheckSource source = this.source;
        if (source != RandomMatchCheckSource.AttentionFragment) {
            C176L c176l = RandomPKAttentionFragment.Companion;
            if (source == null) {
                source = RandomMatchCheckSource.CheckFragment;
            }
            c176l.getClass();
            Intrinsics.checkNotNullParameter(source, "source");
            RandomPKAttentionFragment randomPKAttentionFragment = new RandomPKAttentionFragment();
            randomPKAttentionFragment.source = source;
            FragmentActivity activity = getActivity();
            if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
                randomPKAttentionFragment.show(supportFragmentManager, "randon_pk_attention_fragment");
            }
            randomPKAttentionFragment.setAutoMatchParams(this.autoMatchParams);
            Boolean bool = this.fromJsb;
            if (bool == null) {
                bool = Boolean.FALSE;
            }
            randomPKAttentionFragment.setFromJsb(bool);
            String str = this.jsbMatchInfo;
            if (str == null) {
                str = "";
            }
            randomPKAttentionFragment.setJsbMatchInfo(str);
        }
    }

    private final void logDialogShow() {
        RandomMatchCheckSource randomMatchCheckSource = this.source;
        if (randomMatchCheckSource != RandomMatchCheckSource.PKUserListFragment && randomMatchCheckSource != RandomMatchCheckSource.MultiPKUserListFragment) {
            if (randomMatchCheckSource == RandomMatchCheckSource.AttentionFragment) {
                String source = C20876716fy.LIZJ(this.launchSource);
                Intrinsics.checkNotNullParameter(source, "source");
                HashMap map = new HashMap();
                map.put("source", source);
                C20876716fy.LIZ(map);
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_randommatch_reject_announcement_page_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
            return;
        }
        String connection_type = C20876716fy.LIZIZ(randomMatchCheckSource);
        Intrinsics.checkNotNullParameter(connection_type, "connection_type");
        HashMap map2 = new HashMap();
        map2.put("connection_type", connection_type);
        C20876716fy.LIZ(map2);
        C1148580fsz c1148580fsz2 = new C1148580fsz();
        new C1148680ft9(c1148580fsz2.LIZ).LIZIZ(map2);
        RevenueGlobalScope.Companion companion2 = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF2 = ScopeManager.LJFF(companion2, InterfaceC20867216eR.class);
        if (objLJFF2 != null) {
            ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("livesdk_randommatch_announcement_page_show", c1148580fsz2.LIZIZ, c1148580fsz2.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public final void setAutoMatchParams(C20982616x3 c20982616x3) {
        this.autoMatchParams = c20982616x3;
    }

    public static final Unit onConfirmeBtnClick$lambda$11(Throwable th) {
        C21223317um.LIZJ(4, "random_pk_check_fragment", "on confirm autocheck error", null);
        return Unit.INSTANCE;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.176I
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.hideKeyBoard();
            }
        });
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setLayout(-1, C1621630sBy.LIZJ(373.0f));
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setSoftInputMode(48);
            window.setWindowAnimations(R.style.__res_0x7f120ba7);
        }
    }

    @JvmStatic
    public static final RandomPKCheckFragment newInstance(RandomMatchCheckSource source) {
        C176G c176g = Companion;
        c176g.getClass();
        Intrinsics.checkNotNullParameter(source, "source");
        Boolean bool = Boolean.FALSE;
        c176g.getClass();
        return C176G.LIZ(source, null, bool, "");
    }

    private final void logClick(String choice) {
        RandomMatchCheckSource randomMatchCheckSource = this.source;
        if (randomMatchCheckSource != RandomMatchCheckSource.PKUserListFragment && randomMatchCheckSource != RandomMatchCheckSource.MultiPKUserListFragment) {
            if (randomMatchCheckSource == RandomMatchCheckSource.AttentionFragment) {
                String source = C20876716fy.LIZJ(this.launchSource);
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(choice, "choice");
                HashMap map = new HashMap();
                map.put("source", source);
                map.put("choice", choice);
                C20876716fy.LIZ(map);
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_randommatch_reject_announcement_page_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
            return;
        }
        String connection_type = C20876716fy.LIZIZ(randomMatchCheckSource);
        Intrinsics.checkNotNullParameter(connection_type, "connection_type");
        Intrinsics.checkNotNullParameter(choice, "choice");
        HashMap map2 = new HashMap();
        map2.put("connection_type", connection_type);
        map2.put("choice", choice);
        C20876716fy.LIZ(map2);
        C1148580fsz c1148580fsz2 = new C1148580fsz();
        new C1148680ft9(c1148580fsz2.LIZ).LIZIZ(map2);
        RevenueGlobalScope.Companion companion2 = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF2 = ScopeManager.LJFF(companion2, InterfaceC20867216eR.class);
        if (objLJFF2 != null) {
            ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("livesdk_randommatch_announcement_page_click", c1148580fsz2.LIZIZ, c1148580fsz2.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.176J
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return RandomPKCheckFragment.onViewCreated$lambda$4();
            }
        });
        logDialogShow();
    }

    @JvmStatic
    public static final RandomPKCheckFragment newInstance(RandomMatchCheckSource source, RandomMatchCheckSource randomMatchCheckSource) {
        C176G c176g = Companion;
        c176g.getClass();
        Intrinsics.checkNotNullParameter(source, "source");
        Boolean bool = Boolean.FALSE;
        c176g.getClass();
        return C176G.LIZ(source, randomMatchCheckSource, bool, "");
    }

    public static final Unit onConfirmeBtnClick$lambda$9(RandomPKCheckFragment randomPKCheckFragment, ExtraResponse extraResponse) {
        C21223317um.LIZJ(4, "random_pk_check_fragment", "on confirm autocheck succeed", null);
        C210030170v.d.getClass();
        C210031170w.LIZJ(true, true);
        randomPKCheckFragment.dismiss();
        if (Intrinsics.areEqual(randomPKCheckFragment.fromJsb, Boolean.TRUE)) {
            AnonymousClass1768.LJIJJLI(true);
            InterfaceC20862616dh.a2.getClass();
            C20985616xX c20985616xXLIZ = C20864516e0.LIZ();
            if (c20985616xXLIZ != null) {
                String str = randomPKCheckFragment.jsbMatchInfo;
                if (str == null) {
                    str = "";
                }
                c20985616xXLIZ.al1(str);
            }
            return Unit.INSTANCE;
        }
        C20982616x3 c20982616x3 = randomPKCheckFragment.autoMatchParams;
        if (c20982616x3 != null) {
            InterfaceC20946916rI interfaceC20946916rILJJIL = C20901916k2.LJJIL();
            if (interfaceC20946916rILJJIL != null) {
                interfaceC20946916rILJJIL.LIZLLL(c20982616x3);
            }
            return Unit.INSTANCE;
        }
        if (randomPKCheckFragment.source != RandomMatchCheckSource.AttentionFragment) {
            C210031170w.LIZLLL("announcement_page");
        }
        return Unit.INSTANCE;
    }

    @JvmStatic
    public static final RandomPKCheckFragment newInstance(RandomMatchCheckSource source, RandomMatchCheckSource randomMatchCheckSource, Boolean bool) {
        C176G c176g = Companion;
        c176g.getClass();
        Intrinsics.checkNotNullParameter(source, "source");
        c176g.getClass();
        return C176G.LIZ(source, randomMatchCheckSource, bool, "");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00d2  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View onCreateView(android.view.LayoutInflater r8, android.view.ViewGroup r9, android.os.Bundle r10) {
        /*
            r7 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r0 = 2131574816(0x7f0d4020, float:1.877541E38)
            android.view.View r3 = r8.inflate(r0, r9)
            r0 = 2131381873(0x7f0a4e71, float:1.8384075E38)
            android.view.View r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            boolean r0 = r6 instanceof com.bytedance.android.live.core.widget.HSImageView
            r2 = 0
            if (r0 == 0) goto Ld5
            com.bytedance.android.live.core.widget.HSImageView r6 = (com.bytedance.android.live.core.widget.HSImageView) r6
        L1a:
            r7.noticeImg = r6
            if (r6 == 0) goto L33
            X.16x1 r5 = X.C20982416x1.LIZ
            r5.getClass()
            kotlin.properties.ReadOnlyProperty r4 = X.C20982416x1.LJII
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C20982416x1.LIZIZ
            r0 = 5
            r0 = r1[r0]
            java.lang.Object r0 = r4.getValue(r5, r0)
            java.lang.String r0 = (java.lang.String) r0
            r6.setImageURI(r0)
        L33:
            r0 = 1094713344(0x41400000, float:12.0)
            int r0 = X.C1621630sBy.LIZJ(r0)
            float r1 = (float) r0
            r0 = 0
            com.facebook.drawee.generic.RoundingParams r1 = com.facebook.drawee.generic.RoundingParams.fromCornersRadii(r1, r1, r0, r0)
            com.bytedance.android.live.core.widget.HSImageView r0 = r7.noticeImg
            if (r0 == 0) goto L4e
            com.facebook.drawee.interfaces.DraweeHierarchy r0 = r0.getHierarchy()
            com.facebook.drawee.generic.GenericDraweeHierarchy r0 = (com.facebook.drawee.generic.GenericDraweeHierarchy) r0
            if (r0 == 0) goto L4e
            r0.setRoundingParams(r1)
        L4e:
            r0 = 2131380316(0x7f0a485c, float:1.8380917E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            boolean r0 = r1 instanceof android.widget.LinearLayout
            if (r0 == 0) goto L5c
            r2 = r1
            android.widget.LinearLayout r2 = (android.widget.LinearLayout) r2
        L5c:
            r7.hintToRuleBtn = r2
            if (r2 == 0) goto L6a
            Y.ACListenerS80S0100000_43 r1 = new Y.ACListenerS80S0100000_43
            r0 = 110(0x6e, float:1.54E-43)
            r1.<init>(r7, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L6a:
            r0 = 2131366125(0x7f0a10ed, float:1.8352135E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            android.widget.TextView r2 = (android.widget.TextView) r2
            r7.cancelBtn = r2
            if (r2 == 0) goto L81
            Y.ACListenerS80S0100000_43 r1 = new Y.ACListenerS80S0100000_43
            r0 = 111(0x6f, float:1.56E-43)
            r1.<init>(r7, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L81:
            r0 = 2131371022(0x7f0a240e, float:1.8362067E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            android.widget.TextView r2 = (android.widget.TextView) r2
            r7.confirmBtn = r2
            if (r2 == 0) goto L98
            Y.ACListenerS80S0100000_43 r1 = new Y.ACListenerS80S0100000_43
            r0 = 112(0x70, float:1.57E-43)
            r1.<init>(r7, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L98:
            android.widget.TextView r2 = r7.confirmBtn
            if (r2 == 0) goto Lb3
            com.bytedance.android.live.revlink.impl.constants.RandomMatchCheckSource r0 = r7.source
            if (r0 == 0) goto Ld2
            int[] r1 = X.C20882716gw.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto Lcf
            r0 = 2
            if (r1 != r0) goto Ld2
            java.lang.String r0 = "同意并发起随机匹配"
        Lb0:
            r2.setText(r0)
        Lb3:
            r0 = 2131392887(0x7f0a7977, float:1.8406414E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            android.widget.TextView r2 = (android.widget.TextView) r2
            r7.noticeText = r2
            if (r2 == 0) goto Lcb
            com.bytedance.android.live.revlink.impl.constants.RandomMatchCheckSource r1 = r7.source
            com.bytedance.android.live.revlink.impl.constants.RandomMatchCheckSource r0 = com.bytedance.android.live.revlink.impl.constants.RandomMatchCheckSource.AttentionFragment
            if (r1 != r0) goto Lcc
            java.lang.String r0 = "同意以下协议才可关闭开关"
        Lc8:
            r2.setText(r0)
        Lcb:
            return r3
        Lcc:
            java.lang.String r0 = "发起随机匹配前请阅读并同意以下协议"
            goto Lc8
        Lcf:
            java.lang.String r0 = "同意"
            goto Lb0
        Ld2:
            java.lang.String r0 = "同意并发起随机PK"
            goto Lb0
        Ld5:
            r6 = r2
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.randompkcheck.RandomPKCheckFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
