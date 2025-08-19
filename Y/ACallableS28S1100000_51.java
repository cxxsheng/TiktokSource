package Y;

import X.C034P;
import X.C1904620zYP;
import X.InterfaceC2335471GNi;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.bytedance.android.live.lynx.ui.LiveLynxAlphaPlayer;
import com.bytedance.ies.xelement.alphavideo.LynxAlphaVideo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.aweme.qrcode.view.ScanQRCodeActivityV2;
import com.ss.android.ugc.aweme.wechattask.DyliteGoldWechatTaskServiceImpl;
import com.ss.android.ugc.aweme.wechattask.WeChatTaskRulesManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes48.dex */
public class ACallableS28S1100000_51 implements Callable {
    public final int $t;
    public Object l1;
    public String s0;

    public static final Object call$0(ACallableS28S1100000_51 aCallableS28S1100000_51) {
        return LynxAlphaVideo.m480setPoster$lambda14((LynxAlphaVideo) aCallableS28S1100000_51.l1, aCallableS28S1100000_51.s0);
    }

    public static final Object call$1(ACallableS28S1100000_51 aCallableS28S1100000_51) {
        return LynxAlphaVideo.m477setLastFrame$lambda18((LynxAlphaVideo) aCallableS28S1100000_51.l1, aCallableS28S1100000_51.s0);
    }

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

    public static final Object call$4(ACallableS28S1100000_51 aCallableS28S1100000_51) {
        ((ScanQRCodeActivityV2) aCallableS28S1100000_51.l1).d4(aCallableS28S1100000_51.s0);
        return null;
    }

    public static final Object call$2(ACallableS28S1100000_51 aCallableS28S1100000_51) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final LiveLynxAlphaPlayer liveLynxAlphaPlayer = (LiveLynxAlphaPlayer) aCallableS28S1100000_51.l1;
        final String str = aCallableS28S1100000_51.s0;
        liveLynxAlphaPlayer.requestBitmapSync(str, new InterfaceC2335471GNi() { // from class: X.1GNd
            @Override // X.InterfaceC2335471GNi
            public final void onFailed() {
                DataSource dataSource = liveLynxAlphaPlayer.mDataSource;
                if (dataSource != null) {
                    dataSource.setAutoRelease(true);
                }
                LiveLynxAlphaPlayer liveLynxAlphaPlayer2 = liveLynxAlphaPlayer;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set video lastFrame failed, lastFrame is ");
                sb.append(str);
                liveLynxAlphaPlayer2.handleErrorMsg(StringBuilderCache.release(sb), liveLynxAlphaPlayer.mResourceURL, -16);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC2335471GNi
            public final void onSuccess(Bitmap bitmap) {
                if (bitmap != 0) {
                    objectRef.element = bitmap;
                }
            }
        });
        return new C1904620zYP(objectRef.element);
    }

    public static final Object call$3(ACallableS28S1100000_51 aCallableS28S1100000_51) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final LiveLynxAlphaPlayer liveLynxAlphaPlayer = (LiveLynxAlphaPlayer) aCallableS28S1100000_51.l1;
        final String str = aCallableS28S1100000_51.s0;
        liveLynxAlphaPlayer.requestBitmapSync(str, new InterfaceC2335471GNi() { // from class: X.1GNe
            @Override // X.InterfaceC2335471GNi
            public final void onFailed() {
                LiveLynxAlphaPlayer liveLynxAlphaPlayer2 = liveLynxAlphaPlayer;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set video poster failed, poster is ");
                sb.append(str);
                liveLynxAlphaPlayer2.handleErrorMsg(StringBuilderCache.release(sb), liveLynxAlphaPlayer.mResourceURL, -15);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC2335471GNi
            public final void onSuccess(Bitmap bitmap) {
                if (bitmap != 0) {
                    objectRef.element = bitmap;
                }
            }
        });
        return new C1904620zYP(objectRef.element);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$5(ACallableS28S1100000_51 aCallableS28S1100000_51) {
        WeChatTaskRulesManager weChatTaskRulesManager = ((DyliteGoldWechatTaskServiceImpl) aCallableS28S1100000_51.l1).rulesManager;
        String str = aCallableS28S1100000_51.s0;
        if (weChatTaskRulesManager.LJ == null) {
            WeChatTaskRulesManager.LIZIZ("rulesInfo is null,not show panel icon");
        } else {
            Aweme aweme = null;
            if (!TextUtils.isEmpty(str)) {
                Iterator it = ((ArrayList) C034P.LIZ).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((Aweme) next).getAid(), str)) {
                        aweme = next;
                        break;
                    }
                }
                aweme = aweme;
            }
            weChatTaskRulesManager.LJ(1, aweme);
        }
        return Unit.INSTANCE;
    }

    public ACallableS28S1100000_51(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
