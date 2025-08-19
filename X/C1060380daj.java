package X;

import X.C1060390dak;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.experiment.CommentPublishBtnInitFixSetting;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.publishbtn.PublishBtnStyle;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.publishbtn.PublishBtnViewModel;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* renamed from: X.0daj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1060380daj extends AbstractC1038750d1q<C1060390dak, PublishBtnViewModel> {
    public final C1055690dTA LJ;

    @Override // X.AbstractC1038750d1q
    public final StateViewModel LJ() {
        return new PublishBtnViewModel(this.LJ, new C1060390dak(PublishBtnStyle.INITIAL_STYLE, new C1060490dau(false, true), new C1060500dav(false), 0));
    }

    public C1060380daj(C1055690dTA inputContext) {
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        this.LJ = inputContext;
    }

    @Override // X.AbstractC1038750d1q
    public final UIModule LIZLLL(StateViewModel stateViewModel) {
        final PublishBtnViewModel viewModel = (PublishBtnViewModel) stateViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        final C1055690dTA c1055690dTA = this.LJ;
        return new BaseCmtInputModule<C1060390dak, PublishBtnViewModel>(c1055690dTA, viewModel) { // from class: X.0dal

            /* renamed from: m, reason: collision with root package name */
            public C1060410dam f2871m;
            public PublishBtnStyle n;

            @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
            public final void LJJII(View rootView) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                super.LJJII(rootView);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ebv);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
                this.f2871m = new C1060410dam(this.e);
            }

            @Override // com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule, X.InterfaceC1038770d1s
            public final void JU(InterfaceC374110Ees interfaceC374110Ees) {
                boolean zDl1;
                C1060410dam c1060410dam;
                C1060410dam c1060410dam2;
                C1060410dam c1060410dam3;
                C1060390dak s = (C1060390dak) interfaceC374110Ees;
                Intrinsics.checkNotNullParameter(s, "s");
                PublishBtnStyle publishBtnStyle = s.LIZ;
                if (((Boolean) CommentPublishBtnInitFixSetting.LIZ.getValue()).booleanValue()) {
                    if (this.n != publishBtnStyle) {
                        zDl1 = true;
                    } else {
                        zDl1 = false;
                    }
                } else {
                    zDl1 = this.a.dl1(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.publishbtn.PublishBtnModule$isBtnChanged$1
                        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                        public Object get(Object obj) {
                            return ((C1060390dak) obj).LIZ;
                        }
                    });
                }
                if (zDl1) {
                    this.n = s.LIZ;
                    C1060410dam c1060410dam4 = this.f2871m;
                    if (c1060410dam4 != null) {
                        Iterator<Map.Entry<PublishBtnStyle, ? extends AbstractC1060450daq>> it = c1060410dam4.LIZ.entrySet().iterator();
                        while (it.hasNext()) {
                            AbstractC1060450daq value = it.next().getValue();
                            ViewGroup viewGroup = value.LIZJ;
                            if (viewGroup != null) {
                                viewGroup.setVisibility(8);
                            }
                            TextView textView = value.LIZIZ;
                            if (textView != null) {
                                textView.setVisibility(8);
                            }
                        }
                    }
                    View view = this.d;
                    if (view != null && (c1060410dam3 = this.f2871m) != null) {
                        PublishBtnStyle style = s.LIZ;
                        Intrinsics.checkNotNullParameter(style, "style");
                        AbstractC1060450daq abstractC1060450daq = c1060410dam3.LIZ.get(style);
                        if (abstractC1060450daq != null) {
                            abstractC1060450daq.LIZ(view, this.a);
                        }
                    }
                }
                if (this.a.dl1(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.publishbtn.PublishBtnModule$renderState$2
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C1060390dak) obj).LIZIZ;
                    }
                }) && (c1060410dam2 = this.f2871m) != null) {
                    PublishBtnStyle style2 = s.LIZ;
                    Intrinsics.checkNotNullParameter(style2, "style");
                    AbstractC1060450daq abstractC1060450daq2 = c1060410dam2.LIZ.get(style2);
                    if (abstractC1060450daq2 != null) {
                        C1060490dau c1060490dau = s.LIZIZ;
                        abstractC1060450daq2.LIZJ(c1060490dau.LIZ, c1060490dau.LIZIZ);
                    }
                }
                if (this.a.dl1(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.publishbtn.PublishBtnModule$renderState$3
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C1060390dak) obj).LIZJ;
                    }
                }) && (c1060410dam = this.f2871m) != null) {
                    PublishBtnStyle style3 = s.LIZ;
                    Intrinsics.checkNotNullParameter(style3, "style");
                    AbstractC1060450daq abstractC1060450daq3 = c1060410dam.LIZ.get(style3);
                    if (abstractC1060450daq3 != null) {
                        abstractC1060450daq3.LIZIZ(s.LIZJ.LIZ);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1055690dTA, viewModel);
                Intrinsics.checkNotNullParameter(c1055690dTA, "inputContext");
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            }
        };
    }
}
