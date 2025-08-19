package Y;

import X.AbstractC1722200uoB;
import X.C0FQJ;
import X.C1715530udQ;
import X.C1723730uqe;
import X.C1728950uz4;
import X.C1736510vBG;
import X.C1736590vBO;
import X.C1736600vBP;
import X.C1736650vBU;
import X.C1737590vD0;
import X.C1740710vI2;
import X.C1898390zOM;
import X.C2354571GzU;
import X.C559630LqQ;
import X.InterfaceC1715540udR;
import X.InterfaceC1731420v33;
import X.InterfaceC1736610vBQ;
import X.InterfaceC1736660vBV;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.PreloadScene;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.markdown.alphaplayer.AlphaVideoView;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ServiceComponentConf;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class ACallableS31S0400000_34 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS31S0400000_34 aCallableS31S0400000_34) {
        C1728950uz4.LJFF((Pair) aCallableS31S0400000_34.l0, (C1728950uz4) aCallableS31S0400000_34.l1, (AdapterController) aCallableS31S0400000_34.l2, (InterfaceC1731420v33) aCallableS31S0400000_34.l3);
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS31S0400000_34 aCallableS31S0400000_34) {
        C1728950uz4.LJFF((Pair) aCallableS31S0400000_34.l0, (C1728950uz4) aCallableS31S0400000_34.l1, (AdapterController) aCallableS31S0400000_34.l2, (InterfaceC1731420v33) aCallableS31S0400000_34.l3);
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS31S0400000_34 aCallableS31S0400000_34) {
        ((C1715530udQ) aCallableS31S0400000_34.l0).LIZJ((InterfaceC1715540udR) aCallableS31S0400000_34.l1, (List) aCallableS31S0400000_34.l2, (PreloadScene) aCallableS31S0400000_34.l3);
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS31S0400000_34 aCallableS31S0400000_34) {
        ((C1723730uqe) aCallableS31S0400000_34.l0).LIZLLL((ServiceComponentConf) aCallableS31S0400000_34.l1, (List) aCallableS31S0400000_34.l2, (List) aCallableS31S0400000_34.l3);
        List list = (List) aCallableS31S0400000_34.l3;
        if (list != null && list.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new AComparatorS85S0000000_34(1));
        }
        ServiceComponentConf serviceComponentConfLIZIZ = ((ServiceComponentConf) aCallableS31S0400000_34.l1).LIZIZ();
        serviceComponentConfLIZIZ.LJI((List) aCallableS31S0400000_34.l3);
        C1723730uqe c1723730uqe = (C1723730uqe) aCallableS31S0400000_34.l0;
        List<AbstractC1722200uoB> listLIZ = c1723730uqe.LIZ(serviceComponentConfLIZIZ, c1723730uqe.b);
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_MENU;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the resultChannelList size ");
        sb.append(listLIZ.size());
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        return listLIZ;
    }

    public static final Object call$3(ACallableS31S0400000_34 aCallableS31S0400000_34) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadBitmapSynchronized bitmap:");
        boolean z2 = true;
        if (((Bitmap) aCallableS31S0400000_34.l0) != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        IMLog.i(StringBuilderCache.release(sb));
        Bitmap bitmap = (Bitmap) aCallableS31S0400000_34.l0;
        if (bitmap != null && !bitmap.isRecycled()) {
            try {
                C1898390zOM.LIZIZ((Bitmap) aCallableS31S0400000_34.l0, (View) aCallableS31S0400000_34.l2, (View) aCallableS31S0400000_34.l1, (C1737590vD0) aCallableS31S0400000_34.l3);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.lig2.LightInteractionAnimaUtils$showSendMsgAnimation$2$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
                z2 = false;
            }
            C0FQJ.LIZLLL(z2);
        } else {
            C0FQJ.LIZLLL(false);
            C1898390zOM.LIZ((View) aCallableS31S0400000_34.l1, null);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS31S0400000_34 aCallableS31S0400000_34) {
        Boolean boolValueOf;
        C2354571GzU c2354571GzU;
        ViewGroup.LayoutParams layoutParams;
        C1736510vBG c1736510vBG = (C1736510vBG) aCallableS31S0400000_34.l0;
        String str = c1736510vBG.LIZIZ;
        if (str != null) {
            Message message = (Message) aCallableS31S0400000_34.l1;
            C1736600vBP c1736600vBP = (C1736600vBP) aCallableS31S0400000_34.l2;
            InterfaceC1736610vBQ interfaceC1736610vBQ = (InterfaceC1736610vBQ) aCallableS31S0400000_34.l3;
            if (message.isSelf()) {
                c1736600vBP.LIZJ();
            }
            C1736650vBU c1736650vBU = c1736600vBP.e;
            c1736650vBU.getClass();
            if (C1736590vBO.h) {
                IMLog.i("SpecialResManager", "startVideoPlayStub isVideoPlaying ");
            } else if (TextUtils.isEmpty(str)) {
                IMLog.i("SpecialResManager", "TextUtils.isEmpty(resStrategy?.playVideoPath)");
            } else {
                C1736590vBO c1736590vBO = c1736650vBU.LIZ;
                if (c1736590vBO != null) {
                    c1736590vBO.d = str;
                    c1736590vBO.tryInflate();
                    View parentView = c1736590vBO.getParentView();
                    if (parentView != null && (layoutParams = parentView.getLayoutParams()) != null && layoutParams.height != -1) {
                        layoutParams.height = -1;
                        View parentView2 = c1736590vBO.getParentView();
                        if (parentView2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(parentView2, layoutParams);
                        }
                    }
                    c1736590vBO.setVisibility(0);
                    View parentView3 = c1736590vBO.getParentView();
                    if (parentView3 != null) {
                        if (c1736590vBO.c == null) {
                            c1736590vBO.c = (AlphaVideoView) parentView3;
                        }
                        AlphaVideoView alphaVideoView = c1736590vBO.c;
                        if (alphaVideoView != null) {
                            Context context = alphaVideoView.getContext();
                            if (context == null) {
                                context = C1740710vI2.LIZJ();
                            }
                            alphaVideoView.LIZ(context, c1736590vBO.a, c1736590vBO.f, c1736590vBO.g);
                        }
                        AlphaVideoView alphaVideoView2 = c1736590vBO.c;
                        if (alphaVideoView2 != null && (c2354571GzU = alphaVideoView2.b) != null) {
                            c2354571GzU.LIZ(alphaVideoView2.a);
                        }
                    }
                    AlphaVideoView alphaVideoView3 = c1736590vBO.c;
                    if (alphaVideoView3 != null) {
                        boolValueOf = Boolean.valueOf(alphaVideoView3.LIZIZ(c1736590vBO.d, false));
                    } else {
                        boolValueOf = null;
                    }
                    if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                        C1736590vBO.h = true;
                        Set<InterfaceC1736660vBV> set = c1736590vBO.e;
                        if (set != null) {
                            Iterator<InterfaceC1736660vBV> it = set.iterator();
                            while (it.hasNext()) {
                                it.next().LIZIZ();
                            }
                        }
                    }
                }
                C1736590vBO c1736590vBO2 = c1736650vBU.LIZ;
                if (c1736590vBO2 != null) {
                    c1736590vBO2.setVisibility(0);
                }
            }
            interfaceC1736610vBQ.LIZIZ(c1736510vBG);
        }
        return Unit.INSTANCE;
    }

    public ACallableS31S0400000_34(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
