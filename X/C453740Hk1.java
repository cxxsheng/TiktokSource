package X;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.bdp.service.plug.bpea.service.BdpBpeaServiceImpl;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaContentProviderService;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.content.provider.ContentResolverEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hk1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C453740Hk1 extends BdpBpeaServiceImpl implements BdpBpeaContentProviderService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaContentProviderService
    public final Uri insert(ContentResolver contentResolver, Uri url, ContentValues contentValues, String str) {
        TokenCert tokenCertWith;
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uriInsert = null;
        if (str != null) {
            tokenCertWith = TokenCert.Companion.with(str);
        } else {
            tokenCertWith = null;
        }
        try {
            uriInsert = ContentResolverEntry.Companion.insert(contentResolver, url, contentValues, tokenCertWith);
            return uriInsert;
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.BdpBpeaContentProviderServiceImpl", "ins", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            C1804870wxW.LIZ.onEvent("BdpBpeaContentProviderServiceImpl_insert", tokenCertWith, e);
            return uriInsert;
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaContentProviderService
    public final int delete(ContentResolver contentResolver, Uri url, String str, String[] strArr, String str2) {
        TokenCert tokenCertWith;
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        Intrinsics.checkNotNullParameter(url, "url");
        if (str2 != null) {
            tokenCertWith = TokenCert.Companion.with(str2);
        } else {
            tokenCertWith = null;
        }
        try {
            return ContentResolverEntry.Companion.delete(contentResolver, url, str, strArr, tokenCertWith);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.BdpBpeaContentProviderServiceImpl", "del", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            C1804870wxW.LIZ.onEvent("BdpBpeaContentProviderServiceImpl_query", tokenCertWith, e);
            return 0;
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaContentProviderService
    public final Cursor query(ContentResolver contentResolver, Uri url, String[] strArr, String str, String[] strArr2, String str2, String str3) {
        TokenCert tokenCertWith;
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        Intrinsics.checkNotNullParameter(url, "url");
        Cursor cursorQuery = null;
        if (str3 != null) {
            tokenCertWith = TokenCert.Companion.with(str3);
        } else {
            tokenCertWith = null;
        }
        try {
            cursorQuery = ContentResolverEntry.Companion.query(contentResolver, url, strArr, str, strArr2, str2, tokenCertWith);
            return cursorQuery;
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.BdpBpeaContentProviderServiceImpl", "q", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            C1804870wxW.LIZ.onEvent("BdpBpeaContentProviderServiceImpl_query", tokenCertWith, e);
            return cursorQuery;
        }
    }
}
