package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.bullet.service.base.utils.Identifier;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hsD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1224980hsD extends Identifier {
    @Override // com.bytedance.ies.bullet.service.base.utils.Identifier
    public final KitType getKitType() {
        String scheme = this.LIZ.getScheme();
        if (scheme != null) {
            int iHashCode = scheme.hashCode();
            if (iHashCode != -1772600516) {
                if (iHashCode != 3213448) {
                    if (iHashCode == 99617003 && scheme.equals("https")) {
                        return KitType.WEB;
                    }
                } else if (scheme.equals("http")) {
                    return KitType.WEB;
                }
            } else if (scheme.equals("lynxview")) {
                return KitType.LYNX;
            }
        }
        return KitType.UNKNOWN;
    }

    @Override // com.bytedance.ies.bullet.service.base.utils.Identifier
    public final String LIZIZ() {
        String string;
        try {
            if (getKitType() == KitType.LYNX && Intrinsics.areEqual(this.LIZ.getAuthority(), "channel")) {
                Uri uri = this.LIZ;
                String cdn = ExtKt.getCDN(uri, "default_bid");
                if (cdn != null) {
                    uri = Uri.parse(cdn);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(it)");
                }
                string = ExtKt.removeQuery(uri);
            } else if (!Intrinsics.areEqual(this.LIZ.getScheme(), "sslocal") && !Intrinsics.areEqual(this.LIZ.getScheme(), "aweme")) {
                string = new Uri.Builder().scheme(this.LIZ.getScheme()).authority(this.LIZ.getAuthority()).path(this.LIZ.getPath()).build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "{\n                // lyn….toString()\n            }");
            } else {
                string = this.LIZ.toString();
                Intrinsics.checkNotNullExpressionValue(string, "{\n                // awe….toString()\n            }");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.ut.bul44", "gideur", "java/lang/Exception", ProfileManager.VERSION);
            BulletLogger.INSTANCE.printReject(e, "BulletLoadUriIdentifier schema", "Monitor");
            string = "";
        }
        if (TextUtils.isEmpty(string)) {
            String string2 = this.LIZ.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "uri.toString()");
            return string2;
        }
        return string;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1224980hsD(Uri uri) {
        super(uri);
        Intrinsics.checkNotNullParameter(uri, "uri");
    }
}
