package X;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.Guideline;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.revlink.impl.pk.feedview.frame.ModeType;
import com.bytedance.android.live.revlink.impl.pk.ui.IMProgressBarLayout;
import com.bytedance.common.utility.UIUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Aw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21029117Aw {
    public final FrameLayout LIZ;
    public final C17C8 LIZIZ;
    public Boolean LIZJ;
    public boolean LIZLLL;
    public C17DJ LJ;
    public C17CJ LJFF;
    public C17E2 LJI;

    public final boolean LIZJ() {
        Boolean boolValueOf;
        ModeType modeType;
        long jIntValue;
        Integer num;
        Integer num2;
        long jIntValue2;
        Integer num3;
        Integer num4;
        boolean z;
        boolean z2;
        String strLIZ;
        String strLIZIZ;
        String str;
        boolean z3;
        Boolean bool = this.LIZJ;
        Boolean bool2 = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool, bool2)) {
            return false;
        }
        AnonymousClass1703 anonymousClass1703 = AnonymousClass1703.LIZ;
        if (anonymousClass1703.LIZ() && !this.LIZLLL) {
            return false;
        }
        C17DJ c17dj = this.LJ;
        if (c17dj != null) {
            if (c17dj.LIZJ != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolValueOf = Boolean.valueOf(z3);
        } else {
            boolValueOf = null;
        }
        this.LIZ.setVisibility(0);
        if (Intrinsics.areEqual(boolValueOf, bool2)) {
            C17DJ c17dj2 = this.LJ;
            if (c17dj2 != null) {
                Intrinsics.checkNotNullParameter(this.LIZIZ, "state");
                C20979616wZ c20979616wZ = c17dj2.LIZJ;
                if (c20979616wZ != null) {
                    Guideline guideline = c17dj2.LIZ;
                    if (guideline != null) {
                        guideline.setGuidelineBegin((int) c20979616wZ.LIZ.LIZIZ.top);
                    }
                    UIUtils.updateLayout(c17dj2.LIZIZ, -3, (int) c20979616wZ.LIZ.LIZIZ.height());
                }
            }
            C17CJ c17cj = this.LJFF;
            if (c17cj != null) {
                C17C8 state = this.LIZIZ;
                Intrinsics.checkNotNullParameter(state, "state");
                if (((Boolean) AnonymousClass1703.LJIIJJI.getValue(anonymousClass1703, AnonymousClass1703.LIZIZ[9])).booleanValue()) {
                    Long l = state.LIZ;
                    if (l != null) {
                        long jLongValue = l.longValue();
                        String str2 = c17cj.LIZJ;
                        if (str2 != null && (str = c17cj.LIZLLL) != null) {
                            c17cj.LIZ(str2, str);
                        } else {
                            C21000716zy c21000716zy = C21000716zy.LIZ;
                            String strLJIIIZ = c21000716zy.LJIIIZ();
                            C2405391IzG c2405391IzG = c21000716zy.LJIILJJIL().get(Long.valueOf(jLongValue));
                            if (c2405391IzG != null && (strLIZIZ = c2405391IzG.LIZIZ()) != null) {
                                strLJIIIZ = strLIZIZ;
                            }
                            String strLJIIIIZZ = c21000716zy.LJIIIIZZ();
                            C2405391IzG c2405391IzG2 = c21000716zy.LJIILJJIL().get(Long.valueOf(jLongValue));
                            if (c2405391IzG2 != null && (strLIZ = c2405391IzG2.LIZ()) != null) {
                                strLJIIIIZZ = strLIZ;
                            }
                            c17cj.LIZ(strLJIIIZ, strLJIIIIZZ);
                        }
                    }
                    HSImageView hSImageView = c17cj.LIZ;
                    if (hSImageView != null) {
                        Integer num5 = state.LJI;
                        if (num5 != null && num5.intValue() == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        C1638160scd.LJFF(hSImageView, z2);
                    }
                    HSImageView hSImageView2 = c17cj.LIZIZ;
                    if (hSImageView2 != null) {
                        Integer num6 = state.LJI;
                        if (num6 != null && num6.intValue() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        C1638160scd.LJFF(hSImageView2, z);
                    }
                }
            }
            C17E2 c17e2 = this.LJI;
            if (c17e2 != null) {
                C17C8 state2 = this.LIZIZ;
                Intrinsics.checkNotNullParameter(state2, "state");
                AbstractC21034217Cv abstractC21034217Cv = state2.LIZJ;
                if (abstractC21034217Cv != null && (modeType = state2.LIZIZ) != null) {
                    if (modeType == ModeType.BreakThough) {
                        IMProgressBarLayout iMProgressBarLayout = c17e2.LIZ;
                        if (iMProgressBarLayout != null) {
                            iMProgressBarLayout.setVisibility(8);
                        }
                    } else if (abstractC21034217Cv instanceof C17D1) {
                        IMProgressBarLayout iMProgressBarLayout2 = c17e2.LIZ;
                        if (iMProgressBarLayout2 != null) {
                            iMProgressBarLayout2.setVisibility(8);
                        }
                    } else {
                        long jIntValue3 = 0;
                        if (modeType == ModeType.PK) {
                            IMProgressBarLayout iMProgressBarLayout3 = c17e2.LIZ;
                            if (iMProgressBarLayout3 != null) {
                                C21032717Cg c21032717Cg = state2.LJ;
                                if (c21032717Cg != null && (num4 = c21032717Cg.LIZ) != null) {
                                    jIntValue2 = num4.intValue();
                                } else {
                                    jIntValue2 = 0;
                                }
                                C21032717Cg c21032717Cg2 = state2.LJ;
                                if (c21032717Cg2 != null && (num3 = c21032717Cg2.LIZLLL) != null) {
                                    jIntValue3 = num3.intValue();
                                }
                                iMProgressBarLayout3.LIZ(jIntValue2, jIntValue3, false);
                            }
                        } else {
                            IMProgressBarLayout iMProgressBarLayout4 = c17e2.LIZ;
                            if (iMProgressBarLayout4 != null) {
                                C21032717Cg c21032717Cg3 = state2.LJ;
                                if (c21032717Cg3 != null && (num2 = c21032717Cg3.LIZ) != null) {
                                    jIntValue = num2.intValue();
                                } else {
                                    jIntValue = 0;
                                }
                                C21032717Cg c21032717Cg4 = state2.LJ;
                                if (c21032717Cg4 != null && (num = c21032717Cg4.LIZLLL) != null) {
                                    jIntValue3 = num.intValue();
                                }
                                iMProgressBarLayout4.LIZ(jIntValue, jIntValue3, true);
                            }
                        }
                        IMProgressBarLayout iMProgressBarLayout5 = c17e2.LIZ;
                        if (iMProgressBarLayout5 != null) {
                            iMProgressBarLayout5.setVisibility(0);
                        }
                    }
                }
            }
            this.LIZ.setImportantForAccessibility(1);
            this.LIZ.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.0Wck
                @Override // android.view.View.AccessibilityDelegate
                public final boolean dispatchPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(event, "event");
                    return true;
                }

                @Override // android.view.View.AccessibilityDelegate
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                }
            });
        }
        return true;
    }

    public final void LIZIZ(Function1<? super C17C8, Unit> procedure) {
        Intrinsics.checkNotNullParameter(procedure, "procedure");
        procedure.invoke(this.LIZIZ);
    }

    public C21029117Aw(FrameLayout container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = container;
        this.LIZIZ = new C17C8();
    }

    public final void LIZ(boolean z) {
        if (Intrinsics.areEqual(this.LIZJ, Boolean.valueOf(z))) {
            return;
        }
        if (!LIZJ()) {
            this.LIZ.setVisibility(4);
        }
        this.LIZJ = Boolean.valueOf(z);
    }
}
