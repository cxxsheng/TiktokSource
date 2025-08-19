package Y;

import X.AbstractC829250WYe;
import X.AbstractC829290WYi;
import X.C0H26;
import X.C0XX8;
import X.C0XXE;
import X.C0XXG;
import X.C0XXH;
import X.C0XXI;
import X.C0XXJ;
import X.C0XXK;
import X.C0XXL;
import X.C0XXY;
import X.C1BQX;
import X.C829260WYf;
import X.C829300WYj;
import X.C831720WdD;
import X.C849520XEd;
import X.C849530XEe;
import X.C849540XEf;
import X.InterfaceC828980WXd;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import android.widget.Toast;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.ui.AutoPlayLottieView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.pad_impl.sidebar.controller.PadSideBarController;
import com.ss.android.ugc.aweme.pad_impl.sidebar.tips.manager.SideBarDotTimeManager;
import com.ss.android.ugc.aweme.pad_impl.sidebar.tips.manager.SideBarTitleTimeManager;
import com.ss.android.ugc.aweme.sec.DmtSec;
import com.ss.android.ugc.aweme.sidebar.component.HomeSideBarEntryComponent;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class AContinuationS669S0100000_20 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            case 7:
                return then$7(this, task);
            case 8:
                return then$8(this, task);
            case 9:
                return then$9(this, task);
            case 10:
                return then$10(this, task);
            case 11:
                return then$11(this, task);
            default:
                return null;
        }
    }

    public AContinuationS669S0100000_20(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$1(AContinuationS669S0100000_20 aContinuationS669S0100000_20, Task task) {
        C0XX8 c0xx8 = (C0XX8) task.getResult();
        if (c0xx8 == null) {
            return null;
        }
        C0XXH c0xxh = (C0XXH) aContinuationS669S0100000_20.l0;
        c0xxh.d = c0xx8;
        C0XXG<C0XX8> c0xxg = c0xxh.e;
        if (c0xxg != null) {
            c0xxg.LIZIZ(c0xx8, null);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$10(AContinuationS669S0100000_20 aContinuationS669S0100000_20, Task task) {
        C0XX8 c0xx8 = (C0XX8) task.getResult();
        if (c0xx8 == null) {
            return null;
        }
        C0XXI c0xxi = (C0XXI) aContinuationS669S0100000_20.l0;
        c0xxi.d = c0xx8;
        C0XXG<C0XX8> c0xxg = c0xxi.e;
        if (c0xxg != null) {
            c0xxg.LIZIZ(c0xx8, null);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$2(AContinuationS669S0100000_20 aContinuationS669S0100000_20, Task task) {
        C0XX8 c0xx8 = (C0XX8) task.getResult();
        if (c0xx8 == null) {
            return null;
        }
        C0XXK c0xxk = (C0XXK) aContinuationS669S0100000_20.l0;
        c0xxk.d = c0xx8;
        C0XXG<C0XX8> c0xxg = c0xxk.e;
        if (c0xxg != null) {
            c0xxg.LIZIZ(c0xx8, null);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$3(AContinuationS669S0100000_20 aContinuationS669S0100000_20, Task task) {
        C0XX8 c0xx8 = (C0XX8) task.getResult();
        if (c0xx8 == null) {
            return null;
        }
        C0XXL c0xxl = (C0XXL) aContinuationS669S0100000_20.l0;
        c0xxl.getClass();
        c0xxl.d = c0xx8;
        C0XXG<C0XX8> c0xxg = c0xxl.e;
        if (c0xxg != null) {
            c0xxg.LIZIZ(c0xx8, null);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$6(AContinuationS669S0100000_20 aContinuationS669S0100000_20, Task task) {
        DmtSec.INSTANCE.reportEvent();
        Context context = DmtSec.mContext;
        if (context != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, (C0H26) aContinuationS669S0100000_20.l0);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$8(AContinuationS669S0100000_20 aContinuationS669S0100000_20, Task task) {
        C0XX8 c0xx8 = (C0XX8) task.getResult();
        if (c0xx8 == null) {
            return null;
        }
        C0XXJ c0xxj = (C0XXJ) aContinuationS669S0100000_20.l0;
        c0xxj.d = c0xx8;
        C0XXG<C0XX8> c0xxg = c0xxj.e;
        if (c0xxg != null) {
            c0xxg.LIZIZ(c0xx8, null);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$9(AContinuationS669S0100000_20 aContinuationS669S0100000_20, Task task) {
        Context context = (Context) aContinuationS669S0100000_20.l0;
        if (((Boolean) task.getResult()).booleanValue()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, R.string.__res_0x7f118bbf, 1));
            return null;
        }
        return null;
    }

    public static final Object then$0(AContinuationS669S0100000_20 aContinuationS669S0100000_20, Task task) {
        C0XX8 c0xx8 = (C0XX8) task.getResult();
        if (c0xx8 != null) {
            C0XXY c0xxy = (C0XXY) aContinuationS669S0100000_20.l0;
            c0xxy.getClass();
            c0xxy.d = c0xx8;
            C0XXG<C0XX8> c0xxg = c0xxy.e;
            if (c0xxg != null) {
                c0xxg.LIZIZ(c0xx8, new ALambdaS851S0100000_20(c0xxy, 267));
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object then$4(AContinuationS669S0100000_20 aContinuationS669S0100000_20, Task task) {
        C0XX8 c0xx8 = (C0XX8) task.getResult();
        if (c0xx8 != null) {
            C0XXE c0xxe = (C0XXE) aContinuationS669S0100000_20.l0;
            c0xxe.getClass();
            c0xxe.d = c0xx8;
            C0XXG<C0XX8> c0xxg = c0xxe.e;
            if (c0xxg != null) {
                c0xxg.LIZIZ(c0xx8, new ALambdaS851S0100000_20(c0xxe, 444));
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object] */
    public static final Object then$11(AContinuationS669S0100000_20 aContinuationS669S0100000_20, Task task) {
        InterfaceC828980WXd<T> interfaceC828980WXd;
        AbstractC829290WYi abstractC829290WYi = (AbstractC829290WYi) aContinuationS669S0100000_20.l0;
        ?? result = task.getResult();
        if (result != 0) {
            abstractC829290WYi.q = result;
            InterfaceC828980WXd<T> interfaceC828980WXd2 = abstractC829290WYi.p;
            if (interfaceC828980WXd2 != 0) {
                interfaceC828980WXd2.updateData(result);
            }
            if (result instanceof AbstractC829250WYe) {
                Lazy lazy = PadSideBarController.LIZ;
                String businessId = abstractC829290WYi.a.LIZJ;
                C829300WYj c829300WYjLIZ = ((AbstractC829250WYe) result).LIZ();
                Intrinsics.checkNotNullParameter(businessId, "businessId");
                if (c829300WYjLIZ != null) {
                    Keva keva = C829260WYf.LIZ;
                    if (!C829260WYf.LIZ(c829300WYjLIZ.LIZLLL(), businessId)) {
                        long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
                        if (serverTime > 0 && serverTime >= c829300WYjLIZ.LIZJ() && serverTime <= c829300WYjLIZ.LIZ() && (interfaceC828980WXd = abstractC829290WYi.p) != 0) {
                            interfaceC828980WXd.updateDotTip(true);
                        }
                    }
                }
            }
        } else {
            abstractC829290WYi.getClass();
        }
        return Unit.INSTANCE;
    }

    public static final Object then$5(AContinuationS669S0100000_20 aContinuationS669S0100000_20, Task task) {
        C831720WdD c831720WdDLJFF;
        C829300WYj c829300WYjLJ;
        C849540XEf c849540XEf = ((C849530XEe) aContinuationS669S0100000_20.l0).h;
        if (c849540XEf != null && (c829300WYjLJ = c849540XEf.LJ()) != null) {
            C849530XEe c849530XEe = (C849530XEe) aContinuationS669S0100000_20.l0;
            C849520XEd c849520XEd = c849530XEe.a;
            SideBarDotTimeManager sideBarDotTimeManager = new SideBarDotTimeManager(c849520XEd.LIZIZ, c849520XEd.LIZ, c829300WYjLJ);
            sideBarDotTimeManager.LIZIZ();
            c849530XEe.g = sideBarDotTimeManager;
            c849530XEe.i.add(Observable.timer(601L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS493S0200000_20(c849530XEe, c829300WYjLJ, 70), 44)));
        }
        C849540XEf c849540XEf2 = ((C849530XEe) aContinuationS669S0100000_20.l0).h;
        if (c849540XEf2 != null && (c831720WdDLJFF = c849540XEf2.LJFF()) != null) {
            C849530XEe c849530XEe2 = (C849530XEe) aContinuationS669S0100000_20.l0;
            C849520XEd c849520XEd2 = c849530XEe2.a;
            SideBarTitleTimeManager sideBarTitleTimeManager = new SideBarTitleTimeManager(c849520XEd2.LIZIZ, c849520XEd2.LIZ, c831720WdDLJFF);
            sideBarTitleTimeManager.LIZIZ();
            c849530XEe2.f = sideBarTitleTimeManager;
        }
        return Unit.INSTANCE;
    }

    public static final Object then$7(AContinuationS669S0100000_20 aContinuationS669S0100000_20, Task task) {
        if (((Pair) task.getResult()).getFirst() != null && ((Pair) task.getResult()).getSecond() != null && ((HomeSideBarEntryComponent) aContinuationS669S0100000_20.l0).l != null) {
            C1BQX.LIZIZ.LIZLLL("HomeSideBarEntryComponent", "dark and light images load success");
            FrameLayout frameLayout = ((HomeSideBarEntryComponent) aContinuationS669S0100000_20.l0).l;
            if (frameLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            }
            HomeSideBarEntryComponent homeSideBarEntryComponent = (HomeSideBarEntryComponent) aContinuationS669S0100000_20.l0;
            DuxImageView duxImageView = homeSideBarEntryComponent.f12670m;
            if (duxImageView != null) {
                duxImageView.setImageBitmap((Bitmap) ((Pair) task.getResult()).getFirst());
                duxImageView.setVisibility(8);
                FrameLayout frameLayout2 = homeSideBarEntryComponent.l;
                if (frameLayout2 != null) {
                    frameLayout2.addView(duxImageView);
                }
            }
            HomeSideBarEntryComponent homeSideBarEntryComponent2 = (HomeSideBarEntryComponent) aContinuationS669S0100000_20.l0;
            DuxImageView duxImageView2 = homeSideBarEntryComponent2.n;
            if (duxImageView2 != null) {
                duxImageView2.setImageBitmap((Bitmap) ((Pair) task.getResult()).getSecond());
                duxImageView2.setVisibility(8);
                FrameLayout frameLayout3 = homeSideBarEntryComponent2.l;
                if (frameLayout3 != null) {
                    frameLayout3.addView(duxImageView2);
                }
            }
            HomeSideBarEntryComponent homeSideBarEntryComponent3 = (HomeSideBarEntryComponent) aContinuationS669S0100000_20.l0;
            homeSideBarEntryComponent3.getClass();
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            boolean z = false;
            if (topTabAbility != null && !topTabAbility.isCurrentDarkMode(false)) {
                z = true;
            }
            homeSideBarEntryComponent3.LJIJJLI(!z);
            AutoPlayLottieView autoPlayLottieView = ((HomeSideBarEntryComponent) aContinuationS669S0100000_20.l0).k;
            if (autoPlayLottieView != null) {
                autoPlayLottieView.pauseAnimation();
            }
            ((HomeSideBarEntryComponent) aContinuationS669S0100000_20.l0).k = null;
        } else {
            C1BQX.LIZIZ.LIZ("HomeSideBarEntryComponent", "downLoad degrade image failed!");
            ThreadUtils.LIZ((Runnable) ((HomeSideBarEntryComponent) aContinuationS669S0100000_20.l0).v.getValue());
            ((HomeSideBarEntryComponent) aContinuationS669S0100000_20.l0).LJJ();
        }
        return Unit.INSTANCE;
    }
}
