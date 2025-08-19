package X;

import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchIaaIapMusicTimeFixSettings;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C867980Xub implements C0Y9R {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final View LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Long> LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public Aweme LJFF;
    public C867990Xuc LJI;
    public boolean LJII;

    @Override // X.C0Y9R
    public final void LJJJLIIL() {
    }

    public final long LIZIZ() {
        Long lInvoke = this.LIZJ.invoke();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getNonNullPosition] position:");
        sb.append(lInvoke);
        sb.append(" funHashCode:");
        sb.append(this.LIZJ.hashCode());
        C1181130gjU.LIZ("IaaPaidCover", StringBuilderCache.release(sb));
        if (lInvoke != null) {
            return lInvoke.longValue();
        }
        return -1L;
    }

    public final AbstractC868010Xue LIZ(Long l) {
        long jLongValue;
        Aweme aweme = this.LJFF;
        if (aweme == null) {
            return C868090Xum.LIZ;
        }
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -1;
        }
        return C868020Xuf.LIZIZ(jLongValue, aweme);
    }

    public final void LIZLLL(Aweme aweme) {
        C867990Xuc c867990Xuc;
        Aweme aweme2 = this.LJFF;
        if (aweme2 != null) {
            aweme2.update(aweme);
        }
        Object objLIZ = LIZ(null);
        if ((objLIZ instanceof InterfaceC863410XnE) && (c867990Xuc = this.LJI) != null) {
            c867990Xuc.LIZLLL("updateAweme", (InterfaceC863410XnE) objLIZ, this.LJFF, LIZIZ(), this.LJII);
        }
    }

    @Override // X.C0Y9R
    public final void LJJJJLL(boolean z) {
        if (this.LJ) {
            C1181130gjU.LIZJ("IaaPaidCover", "[showCover] ftIaaDisable");
            return;
        }
        Object objLIZ = LIZ(null);
        if (!(objLIZ instanceof InterfaceC863410XnE)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[showCover] illegal iaaType:");
            sb.append(objLIZ);
            sb.append(" aweme:");
            sb.append(C864970Xpk.LIZ(this.LJFF));
            C1181130gjU.LIZ("IaaPaidCover", StringBuilderCache.release(sb));
            return;
        }
        C867990Xuc c867990Xuc = this.LJI;
        if (c867990Xuc == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[showCover] iaaV==null! isFinish:");
            sb2.append(z);
            sb2.append(" aweme:");
            sb2.append(C864970Xpk.LIZ(this.LJFF));
            C1181130gjU.LIZ("IaaPaidCover", StringBuilderCache.release(sb2));
            return;
        }
        c867990Xuc.LIZLLL("showCover", (InterfaceC863410XnE) objLIZ, this.LJFF, LIZIZ(), this.LJII);
    }

    @Override // X.C0Y9R
    public final void LJJJJZ(boolean z) {
        if (this.LJ) {
            C1181130gjU.LIZJ("IaaPaidCover", "[hideCover] ftIaaDisable");
            return;
        }
        Object objLIZ = LIZ(Long.valueOf(LIZIZ()));
        if (Intrinsics.areEqual(objLIZ, C868060Xuj.LIZ)) {
            return;
        }
        if (!(objLIZ instanceof InterfaceC863410XnE)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[hideCover] illegal iaaType:");
            sb.append(objLIZ);
            sb.append(" aweme:");
            sb.append(C864970Xpk.LIZ(this.LJFF));
            C1181130gjU.LIZ("IaaPaidCover", StringBuilderCache.release(sb));
            return;
        }
        C867990Xuc c867990Xuc = this.LJI;
        if (c867990Xuc == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[hideCover] iaaV==null! withAnim:");
            sb2.append(z);
            sb2.append(" aweme:");
            sb2.append(C864970Xpk.LIZ(this.LJFF));
            C1181130gjU.LIZ("IaaPaidCover", StringBuilderCache.release(sb2));
            return;
        }
        c867990Xuc.LIZLLL("hideCover", (InterfaceC863410XnE) objLIZ, this.LJFF, LIZIZ(), this.LJII);
    }

    @Override // X.C0Y9R
    public final void LJJJJZI(Aweme aweme) {
        int visibility;
        ArrayList arrayList;
        Object objCreateFailure;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        String strLIZJ;
        if (this.LJ) {
            C1181130gjU.LIZJ("IaaPaidCover", "[bindCover] ftIaaDisable");
            return;
        }
        String strLIZ = C864970Xpk.LIZ(this.LJFF);
        this.LJFF = aweme;
        Object objLIZ = LIZ(null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("iaaType:");
        sb.append(objLIZ);
        StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.ruu);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            visibility = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getVisibility();
        } else {
            visibility = 0;
        }
        if (objLIZ instanceof InterfaceC863410XnE) {
            if (this.LJI == null) {
                ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.szw);
                if (viewStub != null) {
                    try {
                        viewStub.setLayoutInflater(new C1167820gO1(this.LIZ.getContext()));
                        viewStub.setLayoutResource(R.layout.__res_0x7f0d3111);
                        objCreateFailure = viewStub.inflate();
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.cov.ia", "set3vifnee", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) objCreateFailure;
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.fa6);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    try {
                        C867990Xuc c867990Xuc = new C867990Xuc(new ALambdaS852S0100000_21(this, 528), new ALambdaS852S0100000_21(this, 529), CollectionsKt__CollectionsKt.arrayListOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.xid)), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this.LIZLLL);
                        c867990Xuc.LJIILJJIL = new WeakReference<>(this.LIZIZ);
                        this.LJI = c867990Xuc;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.cov.ia", "set3vifnee", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[setupViewIfNeed] error:");
                        sb3.append(e.getMessage());
                        C1181130gjU.LIZIZ("IaaPaidCover", StringBuilderCache.release(sb3), e);
                    }
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[setupViewIfNeed] view:");
                View view = this.LIZ;
                if (view != null) {
                    numValueOf = Integer.valueOf(view.hashCode());
                } else {
                    numValueOf = null;
                }
                sb4.append(numValueOf);
                sb4.append(" vContainer:");
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    numValueOf2 = Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.hashCode());
                } else {
                    numValueOf2 = null;
                }
                sb4.append(numValueOf2);
                sb4.append(" stub:");
                if (viewStub != null) {
                    numValueOf3 = Integer.valueOf(viewStub.hashCode());
                } else {
                    numValueOf3 = null;
                }
                sb4.append(numValueOf3);
                sb4.append(" aweme:");
                sb4.append(C864970Xpk.LIZ(this.LJFF));
                sb4.append(" iaaV:");
                C867990Xuc c867990Xuc2 = this.LJI;
                if (c867990Xuc2 != null) {
                    strLIZJ = c867990Xuc2.LIZJ();
                } else {
                    strLIZJ = null;
                }
                sb4.append(strLIZJ);
                C1181130gjU.LIZ("IaaPaidCover", StringBuilderCache.release(sb4));
            }
            C867990Xuc c867990Xuc3 = this.LJI;
            if (c867990Xuc3 == null) {
                sb2.append(" iaaV==null!");
            } else {
                sb2.append(" iaaVOK");
                c867990Xuc3.LIZLLL("bindCover", (InterfaceC863410XnE) objLIZ, aweme, LIZIZ(), this.LJII);
            }
        } else {
            sb2.append(" reset");
            C867990Xuc c867990Xuc4 = this.LJI;
            if (c867990Xuc4 != null) {
                C1181130gjU.LIZ("IaaPaidCover", "[reset] ");
                View viewLIZ = c867990Xuc4.LIZ();
                if (viewLIZ != null) {
                    C864970Xpk.LIZIZ(0, viewLIZ);
                }
                View viewLIZIZ = c867990Xuc4.LIZIZ();
                if (viewLIZIZ != null) {
                    C864970Xpk.LIZIZ(visibility, viewLIZIZ);
                }
                C864970Xpk.LIZIZ(8, c867990Xuc4.LIZLLL);
                Object tag = c867990Xuc4.LIZLLL.getTag(R.id.w_o_res_0x7f0a97e8);
                if ((tag instanceof ArrayList) && (arrayList = (ArrayList) tag) != null) {
                    Iterator it = arrayList.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (next instanceof WeakReference) {
                            Object obj = ((Reference) next).get();
                            if (obj instanceof View) {
                                C864970Xpk.LIZIZ(0, (View) obj);
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("[revertConflictTag] ");
                                sb5.append(obj);
                                C1181130gjU.LIZ("IaaPaidCover", StringBuilderCache.release(sb5));
                            }
                        }
                    }
                }
            }
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("[bindCover] ");
        sb6.append((Object) sb2);
        sb6.append(" aweme:");
        sb6.append(C864970Xpk.LIZ(aweme));
        sb6.append(" \n ");
        sb6.append(strLIZ);
        C1181130gjU.LIZ("IaaPaidCover", StringBuilderCache.release(sb6));
    }

    public final void LIZJ(long j, Function1<? super Boolean, Unit> function1) {
        Integer numValueOf;
        Object objLIZ = LIZ(Long.valueOf(j));
        if (!(objLIZ instanceof InterfaceC863410XnE)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[onPlayProgressChanged] illegal iaaType:");
            sb.append(objLIZ);
            sb.append(' ');
            C1181130gjU.LIZ("IaaPaidCover", StringBuilderCache.release(sb));
            return;
        }
        if (Intrinsics.areEqual(objLIZ, C868060Xuj.LIZ)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[onPlayProgressChanged] iaaType:PreviewEnd invoke:");
            if (function1 != null) {
                numValueOf = Integer.valueOf(function1.hashCode());
            } else {
                numValueOf = null;
            }
            sb2.append(numValueOf);
            C1181130gjU.LIZ("IaaPaidCover", StringBuilderCache.release(sb2));
            if (SearchIaaIapMusicTimeFixSettings.LIZ()) {
                if (function1 != null) {
                    function1.invoke(Boolean.TRUE);
                }
            } else if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
        }
        C867990Xuc c867990Xuc = this.LJI;
        if (c867990Xuc != null) {
            c867990Xuc.LIZLLL("play", (InterfaceC863410XnE) objLIZ, this.LJFF, j, this.LJII);
        }
    }

    public C867980Xub(View view, Function0<Unit> function0, Function0<Long> currentPosition, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(currentPosition, "currentPosition");
        this.LIZ = view;
        this.LIZIZ = function0;
        this.LIZJ = currentPosition;
        this.LIZLLL = z;
        this.LJ = SearchIterationCodeSettings.LIZIZ("ft_iaa");
    }
}
