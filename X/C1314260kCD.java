package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.model.PreviewVideoConfig;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.model.RemindType;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.module.EditSelectVideoModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kCD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1314260kCD extends Fragment implements SceneInterface {
    public static final /* synthetic */ int f = 0;
    public DmtLoadingLayout c;
    public AppCompatImageButton d;
    public final List<AbstractC1314280kCF> e = new ArrayList();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/antiaddiction/ui/previewvideo/PreviewVideoPlayFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PreviewVideoPlayFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        Iterator<AbstractC1314280kCF> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().LIZJ();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        Iterator<AbstractC1314280kCF> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        Iterator<AbstractC1314280kCF> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().LJ();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        PreviewVideoConfig previewVideoConfig;
        AbstractC1314320kCJ abstractC1314320kCJ;
        Object c1314250kCC;
        AbstractC1314320kCJ abstractC1314320kCJ2;
        Object c1314250kCC2;
        AbstractC1314320kCJ abstractC1314320kCJ3;
        Object c1314250kCC3;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && (previewVideoConfig = (PreviewVideoConfig) arguments.getParcelable("preview_config")) != null) {
            int i = C1299480joN.LIZ[previewVideoConfig.c.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            DmtToast.makeNeutralToast(getContext(), "视频不可用").show();
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) previewVideoConfig.a);
                    ((ArrayList) this.e).add(new C1319280kKJ(str, this));
                    ((ArrayList) this.e).add(new C08GY(this));
                    RemindType remindType = previewVideoConfig.b;
                    final Context context = getContext();
                    Intrinsics.checkNotNullParameter(remindType, "remindType");
                    int i2 = C1299500joP.LIZ[remindType.ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            DmtToast.makeNeutralToast(getContext(), "视频不可用").show();
                            return;
                        }
                        abstractC1314320kCJ3 = new AbstractC1314520kCd(context) { // from class: X.0kCc
                            @Override // X.AbstractC1314320kCJ
                            public final int LIZIZ() {
                                return R.string.__res_0x7f111dd6;
                            }

                            @Override // X.AbstractC1314320kCJ
                            public final int LIZLLL() {
                                return R.string.__res_0x7f111e1b;
                            }

                            @Override // X.AbstractC1314320kCJ
                            public final int LJFF() {
                                return R.string.__res_0x7f111e17;
                            }

                            @Override // X.AbstractC1314320kCJ
                            public final C1314450kCW LJI(C1314450kCW origin) {
                                Intrinsics.checkNotNullParameter(origin, "origin");
                                return C1314470kCY.LIZ(origin);
                            }
                        };
                    } else {
                        abstractC1314320kCJ3 = new AbstractC1314500kCb(context) { // from class: X.0kCZ
                            @Override // X.AbstractC1314320kCJ
                            public final int LIZIZ() {
                                return R.string.__res_0x7f111e1f;
                            }

                            @Override // X.AbstractC1314320kCJ
                            public final int LIZLLL() {
                                return R.string.__res_0x7f111e1a;
                            }

                            @Override // X.AbstractC1314320kCJ
                            public final int LJFF() {
                                return R.string.__res_0x7f111e17;
                            }

                            @Override // X.AbstractC1314320kCJ
                            public final C1314450kCW LJI(C1314450kCW origin) {
                                Intrinsics.checkNotNullParameter(origin, "origin");
                                return C1314470kCY.LIZ(origin);
                            }
                        };
                    }
                    if (abstractC1314320kCJ3 != null) {
                        if (previewVideoConfig.d) {
                            c1314250kCC3 = new EditSelectVideoModule(R.id.uh9, previewVideoConfig, str, abstractC1314320kCJ3, this);
                        } else {
                            c1314250kCC3 = new C1314250kCC(previewVideoConfig, str, abstractC1314320kCJ3, this);
                        }
                        ((ArrayList) this.e).add(c1314250kCC3);
                        return;
                    }
                    DmtToast.makeNeutralToast(getContext(), "视频不可用").show();
                    return;
                }
                String str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) previewVideoConfig.a);
                ((ArrayList) this.e).add(new C1319280kKJ(str2, this));
                ((ArrayList) this.e).add(new C08GY(this));
                RemindType remindType2 = previewVideoConfig.b;
                final Context context2 = getContext();
                Intrinsics.checkNotNullParameter(remindType2, "remindType");
                int i3 = C1299500joP.LIZ[remindType2.ordinal()];
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        DmtToast.makeNeutralToast(getContext(), "视频不可用").show();
                        return;
                    }
                    abstractC1314320kCJ2 = new AbstractC1314520kCd(context2) { // from class: X.0kCe
                        @Override // X.AbstractC1314320kCJ
                        public final int LIZIZ() {
                            return R.string.__res_0x7f111dd6;
                        }

                        @Override // X.AbstractC1314320kCJ
                        public final int LIZLLL() {
                            return R.string.__res_0x7f111e1b;
                        }

                        @Override // X.AbstractC1314320kCJ
                        public final int LJFF() {
                            return R.string.__res_0x7f111e16;
                        }

                        @Override // X.AbstractC1314320kCJ
                        public final C1314450kCW LJI(C1314450kCW origin) {
                            Intrinsics.checkNotNullParameter(origin, "origin");
                            return origin;
                        }
                    };
                } else {
                    abstractC1314320kCJ2 = new AbstractC1314500kCb(context2) { // from class: X.0kCa
                        @Override // X.AbstractC1314320kCJ
                        public final int LIZIZ() {
                            return R.string.__res_0x7f111e1f;
                        }

                        @Override // X.AbstractC1314320kCJ
                        public final int LIZLLL() {
                            return R.string.__res_0x7f111e1a;
                        }

                        @Override // X.AbstractC1314320kCJ
                        public final int LJFF() {
                            return R.string.__res_0x7f111e16;
                        }

                        @Override // X.AbstractC1314320kCJ
                        public final C1314450kCW LJI(C1314450kCW origin) {
                            Intrinsics.checkNotNullParameter(origin, "origin");
                            return origin;
                        }
                    };
                }
                if (abstractC1314320kCJ2 != null) {
                    if (previewVideoConfig.d) {
                        c1314250kCC2 = new EditSelectVideoModule(R.id.uh9, previewVideoConfig, str2, abstractC1314320kCJ2, this);
                    } else {
                        c1314250kCC2 = new C1314250kCC(previewVideoConfig, str2, abstractC1314320kCJ2, this);
                    }
                    ((ArrayList) this.e).add(c1314250kCC2);
                    return;
                }
                DmtToast.makeNeutralToast(getContext(), "视频不可用").show();
                return;
            }
            String str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) previewVideoConfig.a);
            ((ArrayList) this.e).add(new C1319280kKJ(str3, this));
            ((ArrayList) this.e).add(new C08GY(this));
            RemindType remindType3 = previewVideoConfig.b;
            final Context context3 = getContext();
            Intrinsics.checkNotNullParameter(remindType3, "remindType");
            int i4 = C1299500joP.LIZ[remindType3.ordinal()];
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    DmtToast.makeNeutralToast(getContext(), "视频不可用").show();
                }
                abstractC1314320kCJ = new AbstractC1314520kCd(context3) { // from class: X.0kCg
                    @Override // X.AbstractC1314320kCJ
                    public final int LIZIZ() {
                        return R.string.__res_0x7f111dd6;
                    }

                    @Override // X.AbstractC1314320kCJ
                    public final int LIZLLL() {
                        return R.string.__res_0x7f111e1b;
                    }

                    @Override // X.AbstractC1314320kCJ
                    public final int LJFF() {
                        return R.string.__res_0x7f111e16;
                    }

                    @Override // X.AbstractC1314320kCJ
                    public final C1314450kCW LJI(C1314450kCW origin) {
                        Intrinsics.checkNotNullParameter(origin, "origin");
                        return origin;
                    }
                };
            } else {
                abstractC1314320kCJ = new AbstractC1314500kCb(context3) { // from class: X.0kCf
                    @Override // X.AbstractC1314320kCJ
                    public final int LIZIZ() {
                        return R.string.__res_0x7f111e1f;
                    }

                    @Override // X.AbstractC1314320kCJ
                    public final int LIZLLL() {
                        return R.string.__res_0x7f111e1a;
                    }

                    @Override // X.AbstractC1314320kCJ
                    public final int LJFF() {
                        return R.string.__res_0x7f111e16;
                    }

                    @Override // X.AbstractC1314320kCJ
                    public final C1314450kCW LJI(C1314450kCW origin) {
                        Intrinsics.checkNotNullParameter(origin, "origin");
                        return origin;
                    }
                };
            }
            if (abstractC1314320kCJ != null) {
                if (previewVideoConfig.d) {
                    c1314250kCC = new EditSelectVideoModule(R.id.uh9, previewVideoConfig, str3, abstractC1314320kCJ, this);
                } else {
                    c1314250kCC = new C1314250kCC(previewVideoConfig, str3, abstractC1314320kCJ, this);
                }
                ((ArrayList) this.e).add(c1314250kCC);
                return;
            }
            DmtToast.makeNeutralToast(getContext(), "视频不可用").show();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((C1314310kCI) ViewModelProviders.of(this).get(C1314310kCI.class)).a.observe(this, new C1308004xP(new ALambdaS912S0100000_28(this, 76)));
        AppCompatImageButton appCompatImageButton = this.d;
        if (appCompatImageButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageButton, new ACListenerS40S0100000_2(this, 1734));
        }
        Iterator<AbstractC1314280kCF> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().LJFF(view);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0a3e, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.c = (DmtLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ui__res_0x7f0a86d2);
        this.d = (AppCompatImageButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ugu);
        for (AbstractC1314280kCF abstractC1314280kCF : this.e) {
            Context context = getContext();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, abstractC1314280kCF.a);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            abstractC1314280kCF.LIZIZ(context, inflater, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
