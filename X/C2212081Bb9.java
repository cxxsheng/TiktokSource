package X;

import android.text.TextUtils;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.PreferenceUtils;
import com.byted.cast.common.api.IBindSdkInfoListener;
import com.byted.cast.common.api.ICastSource;
import com.byted.cast.common.auth.AuthUtils;
import com.byted.cast.common.auth.IAuthListener;
import com.byted.cast.common.config.IInitListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.cast.source.ByteCastSourceImpl;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.1Bb9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2212081Bb9 implements IAuthListener {
    public final /* synthetic */ IInitListener LIZ;
    public final /* synthetic */ ByteCastSourceImpl LIZIZ;

    @Override // com.byted.cast.common.auth.IAuthListener
    public final void onSuccess() {
        ByteCastSourceImpl byteCastSourceImpl = this.LIZIZ;
        byteCastSourceImpl.LJJII = true;
        List<String> protocols = AuthUtils.getProtocols(byteCastSourceImpl.LJJ.getServiceContentList("protocols_link"), "source");
        List<String> protocols2 = AuthUtils.getProtocols(this.LIZIZ.LJJ.getServiceContentList("protocols_mirror"), "source");
        if (PreferenceUtils.isByteUserToB()) {
            ByteCastSourceImpl byteCastSourceImpl2 = this.LIZIZ;
            CastLogger castLogger = byteCastSourceImpl2.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("filterByLicenseProtocols: linkProtocols: ");
            sb.append(byteCastSourceImpl2.LJIJI);
            sb.append(", mirrorProtocols: ");
            sb.append(byteCastSourceImpl2.LJIJJ);
            sb.append(", licenseLinks: ");
            sb.append(protocols);
            sb.append(", licenseMirrors: ");
            sb.append(protocols2);
            castLogger.i("ByteCastSourceImpl", StringBuilderCache.release(sb));
            List<String> list = byteCastSourceImpl2.LJIJI;
            if (list != null && ((CopyOnWriteArrayList) list).size() > 0) {
                Iterator it = ((CopyOnWriteArrayList) byteCastSourceImpl2.LJIJI).iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (!TextUtils.isEmpty(str) && (protocols == null || protocols.size() == 0 || !protocols.contains(str))) {
                        it.remove();
                    }
                }
            }
            List<String> list2 = byteCastSourceImpl2.LJIJJ;
            if (list2 != null && ((CopyOnWriteArrayList) list2).size() > 0) {
                Iterator it2 = ((CopyOnWriteArrayList) byteCastSourceImpl2.LJIJJ).iterator();
                while (it2.hasNext()) {
                    String str2 = (String) it2.next();
                    if (!TextUtils.isEmpty(str2) && (protocols2 == null || protocols2.size() == 0 || !protocols2.contains(str2))) {
                        it2.remove();
                    }
                }
            }
        }
        this.LIZIZ.LIZIZ();
        this.LIZIZ.LIZJ();
        this.LIZIZ.LJIL.execute(new Runnable() { // from class: X.1BbV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IInitListener iInitListener = this.a.LIZ;
                if (iInitListener != null) {
                    iInitListener.onSuccess();
                }
                Iterator it3 = ((CopyOnWriteArrayList) this.a.LIZIZ.LJJIJLIJ).iterator();
                while (it3.hasNext()) {
                    ((IBindSdkInfoListener) it3.next()).onByteCastSuccess();
                }
            }
        });
    }

    public C2212081Bb9(ByteCastSourceImpl byteCastSourceImpl, IInitListener iInitListener) {
        this.LIZIZ = byteCastSourceImpl;
        this.LIZ = iInitListener;
    }

    @Override // com.byted.cast.common.auth.IAuthListener
    public final void onFailed(int i, String str, Exception exc) {
        ByteCastSourceImpl byteCastSourceImpl = this.LIZIZ;
        byteCastSourceImpl.LJJII = false;
        if (i == 17010016) {
            List<String> list = byteCastSourceImpl.LJIJI;
            if (list != null) {
                ((CopyOnWriteArrayList) list).clear();
            }
            List<String> list2 = byteCastSourceImpl.LJIJJ;
            if (list2 != null) {
                ((CopyOnWriteArrayList) list2).clear();
            }
            Map<String, ICastSource> map = byteCastSourceImpl.LJIIZILJ;
            if (map != null) {
                map.clear();
            }
            Map<String, ICastSource> map2 = byteCastSourceImpl.LJIJ;
            if (map2 != null) {
                map2.clear();
            }
            byteCastSourceImpl.LIZLLL();
        }
        IInitListener iInitListener = this.LIZ;
        if (iInitListener != null) {
            iInitListener.onError(i, str);
        }
    }
}
