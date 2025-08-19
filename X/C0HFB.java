package X;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.PersistableBundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.network.BdpAppNetService;
import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutEntity;
import com.bytedance.bdp.appbase.service.shortcut.processer.AbstractProcess;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HFB, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HFB extends AbstractProcess {
    public static C0HFC LIZJ;

    @Override // com.bytedance.bdp.appbase.service.shortcut.processer.AbstractProcess
    public final void LIZJ() {
        if (LIZJ != null) {
            GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this.LIZ.LIZ.getApplicationContext(), LIZJ);
            LIZJ = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0HFB(C0HFQ chain) {
        super(chain, null);
        Intrinsics.checkNotNullParameter(chain, "chain");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0HFC] */
    @Override // com.bytedance.bdp.appbase.service.shortcut.processer.AbstractProcess
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.bytedance.bdp.appbase.service.shortcut.processer.AbstractProcess.Action r19) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HFB.LIZLLL(com.bytedance.bdp.appbase.service.shortcut.processer.AbstractProcess$Action):void");
    }

    public static C0HF8 LJ(Context context, ShortcutEntity shortcutEntity) {
        C441300HCb c441300HCb;
        byte[] rawData;
        Intent intent = new Intent();
        String strLIZJ = C0HCX.LIZJ(shortcutEntity);
        intent.putExtra("key_shortcut_id", strLIZJ);
        intent.setData(Uri.parse(shortcutEntity.getLaunchScheme()));
        intent.setAction("android.intent.action.VIEW");
        try {
            intent.setClass(context, GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(shortcutEntity.getLaunchClassName()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.se.sho2.sup3.cus28", "busho8i", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("CustomShortcutManagerCompat", "shortcut launch class not found:", e);
        }
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("key_shortcut_id", strLIZJ);
        C0HF9 c0hf9 = new C0HF9(context, shortcutEntity.getId());
        String icon = shortcutEntity.getIcon();
        BdpRequest.FromSource fromSource = BdpRequest.FromSource.shortcut;
        if (!TextUtils.isEmpty(icon)) {
            try {
                rawData = ((BdpAppNetService) BdpManager.getInst().getService(BdpAppNetService.class)).get(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), icon, null, fromSource, null).getRawData();
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.bd.app.se.sho2.sup3.cus45", "cwur", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("CustomIconCompat", e2);
            }
            if (rawData != null && rawData.length > 0) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(rawData, 0, rawData.length);
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray != null) {
                    c441300HCb = new C441300HCb();
                    c441300HCb.LIZ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray;
                } else {
                    throw new IllegalArgumentException("Bitmap must not be null.");
                }
            } else {
                c441300HCb = null;
            }
            c0hf9.LIZ.LJ = c441300HCb;
            String label = shortcutEntity.getLabel();
            C0HF8 c0hf8 = c0hf9.LIZ;
            c0hf8.LIZLLL = label;
            c0hf8.LJFF = persistableBundle;
            c0hf8.LIZJ = new Intent[]{intent};
            if (!TextUtils.isEmpty(label)) {
                C0HF8 c0hf82 = c0hf9.LIZ;
                Intent[] intentArr = c0hf82.LIZJ;
                if (intentArr != null && intentArr.length != 0) {
                    return c0hf82;
                }
                throw new IllegalArgumentException("Shortcut much have an intent");
            }
            throw new IllegalArgumentException("Shortcut much have a non-empty label");
        }
        throw new IllegalArgumentException("url must not be empty.");
    }
}
