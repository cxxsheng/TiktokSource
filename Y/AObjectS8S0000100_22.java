package Y;

import X.C1150804Vj;
import X.C271440Adf;
import X.C903690ZQm;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.TextureView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.SurfaceRenderView;
import com.bytedance.android.livesdkapi.view.TextureRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.functions.Function0;

/* loaded from: classes16.dex */
public class AObjectS8S0000100_22 implements Function0 {
    public final int $t;
    public long j0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$0(AObjectS8S0000100_22 aObjectS8S0000100_22) {
        Object objLIZIZ;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        long j = aObjectS8S0000100_22.j0;
        int i = C271440Adf.J5;
        ILivePlayerClient clientWithIdentifier = LivePlayer.playerService().getClientWithIdentifier(Long.toString(j));
        if (clientWithIdentifier != null && clientWithIdentifier.getRenderView() != null) {
            IRenderView renderView = clientWithIdentifier.getRenderView();
            Bitmap bitmap = null;
            if (renderView instanceof TextureRenderView) {
                int width = renderView.getWidth();
                int height = renderView.getHeight();
                if (width > 0 && height > 0 && ((TextureView) renderView).isAvailable()) {
                    try {
                        if (renderView.getSelfView().getContext() != null) {
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = Bitmap.createBitmap(renderView.getSelfView().getContext().getResources().getDisplayMetrics(), width, height, Bitmap.Config.RGB_565);
                        } else {
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, Bitmap.Config.RGB_565);
                        }
                    } catch (Exception e) {
                        e = e;
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
                    }
                    try {
                        bitmap = ((TextureRenderView) renderView).getBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    } catch (Exception e2) {
                        e = e2;
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.liv18", "lambda$prepareSmoothBitmap$20", "java/lang/Exception", ProfileManager.VERSION);
                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                        }
                        objLIZIZ = clientWithIdentifier.sharedDataManager().LIZIZ("FrameBitmapMark");
                        boolean zBooleanValue = true;
                        if (objLIZIZ instanceof Boolean) {
                            clientWithIdentifier.sharedDataManager().LIZ("FrameBitmap", bitmap);
                        } else {
                            clientWithIdentifier.sharedDataManager().LIZ("FrameBitmap", bitmap);
                        }
                        return new C1150804Vj(zBooleanValue);
                    }
                }
            } else if ((renderView instanceof SurfaceRenderView) && Build.VERSION.SDK_INT >= 24) {
                C903690ZQm.LIZ(renderView, clientWithIdentifier);
            } else {
                bitmap = clientWithIdentifier.getBitmap();
            }
            objLIZIZ = clientWithIdentifier.sharedDataManager().LIZIZ("FrameBitmapMark");
            boolean zBooleanValue2 = true;
            if (((objLIZIZ instanceof Boolean) || ((zBooleanValue2 = true ^ ((Boolean) objLIZIZ).booleanValue()))) && bitmap != null) {
                clientWithIdentifier.sharedDataManager().LIZ("FrameBitmap", bitmap);
            }
            return new C1150804Vj(zBooleanValue2);
        }
        return C1150804Vj.LIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$1(AObjectS8S0000100_22 aObjectS8S0000100_22) {
        Object objLIZIZ;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        ILivePlayerClient clientWithIdentifier = LivePlayer.playerService().getClientWithIdentifier(Long.toString(aObjectS8S0000100_22.j0));
        if (clientWithIdentifier != null && clientWithIdentifier.getRenderView() != null) {
            IRenderView renderView = clientWithIdentifier.getRenderView();
            Bitmap bitmap = null;
            if (renderView instanceof TextureRenderView) {
                int width = renderView.getWidth();
                int height = renderView.getHeight();
                if (width > 0 && height > 0 && ((TextureView) renderView).isAvailable()) {
                    try {
                        if (renderView.getSelfView().getContext() != null) {
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = Bitmap.createBitmap(renderView.getSelfView().getContext().getResources().getDisplayMetrics(), width, height, Bitmap.Config.RGB_565);
                        } else {
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, Bitmap.Config.RGB_565);
                        }
                    } catch (Exception e) {
                        e = e;
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
                    }
                    try {
                        bitmap = ((TextureRenderView) renderView).getBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    } catch (Exception e2) {
                        e = e2;
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.pl.ses.tas.pre174", "lam12smobit8", "java/lang/Exception", ProfileManager.VERSION);
                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                        }
                        objLIZIZ = clientWithIdentifier.sharedDataManager().LIZIZ("FrameBitmapMark");
                        boolean zBooleanValue = true;
                        if (objLIZIZ instanceof Boolean) {
                            clientWithIdentifier.sharedDataManager().LIZ("FrameBitmap", bitmap);
                        } else {
                            clientWithIdentifier.sharedDataManager().LIZ("FrameBitmap", bitmap);
                        }
                        return new C1150804Vj(zBooleanValue);
                    }
                }
            } else if ((renderView instanceof SurfaceRenderView) && Build.VERSION.SDK_INT >= 24) {
                C903690ZQm.LIZ(renderView, clientWithIdentifier);
            } else {
                bitmap = clientWithIdentifier.getBitmap();
            }
            objLIZIZ = clientWithIdentifier.sharedDataManager().LIZIZ("FrameBitmapMark");
            boolean zBooleanValue2 = true;
            if (((objLIZIZ instanceof Boolean) || ((zBooleanValue2 = true ^ ((Boolean) objLIZIZ).booleanValue()))) && bitmap != null) {
                clientWithIdentifier.sharedDataManager().LIZ("FrameBitmap", bitmap);
            }
            return new C1150804Vj(zBooleanValue2);
        }
        return C1150804Vj.LIZJ;
    }

    public AObjectS8S0000100_22(long j, int i) {
        this.$t = i;
        this.j0 = j;
    }
}
