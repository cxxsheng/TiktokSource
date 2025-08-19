package X;

import android.content.Intent;
import android.net.Uri;
import android.nfc.NdefMessage;
import android.nfc.NdefRecord;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Loo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C558630Loo {
    public static final C558630Loo LIZ = new C558630Loo();

    public static NdefRecord LIZ(Intent intent) {
        if (!Intrinsics.areEqual(intent.getAction(), "android.nfc.action.NDEF_DISCOVERED")) {
            return null;
        }
        Parcelable[] parcelableArrayExtra = intent.getParcelableArrayExtra("android.nfc.extra.NDEF_MESSAGES");
        boolean z = true;
        if (parcelableArrayExtra != null && parcelableArrayExtra.length != 0) {
            z = false;
        }
        if (z) {
            CJHelper.LIZJ().e("NfcDataHelper", "getFirstRecordFromTag: messages is empty");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : parcelableArrayExtra) {
            if (parcelable instanceof NdefMessage) {
                NdefRecord[] records = ((NdefMessage) parcelable).getRecords();
                Intrinsics.checkNotNullExpressionValue(records, "getRecords(...)");
                for (NdefRecord ndefRecord : records) {
                    Intrinsics.checkNotNull(ndefRecord);
                    arrayList.add(ndefRecord);
                }
            }
        }
        if (arrayList.isEmpty()) {
            CJHelper.LIZJ().e("NfcDataHelper", "getFirstRecordFromTag: recordList is empty");
            return null;
        }
        return (NdefRecord) arrayList.get(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0074 A[PHI: r4
      0x0074: PHI (r4v5 java.lang.String) = (r4v1 java.lang.String), (r4v6 java.lang.String) binds: [B:33:0x0072, B:31:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007c A[PHI: r4
      0x007c: PHI (r4v4 java.lang.String) = (r4v1 java.lang.String), (r4v5 java.lang.String) binds: [B:33:0x0072, B:35:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007f A[PHI: r4 r5
      0x007f: PHI (r4v2 java.lang.String) = (r4v4 java.lang.String), (r4v5 java.lang.String) binds: [B:37:0x007d, B:35:0x007a] A[DONT_GENERATE, DONT_INLINE]
      0x007f: PHI (r5v1 java.lang.String) = (r5v3 java.lang.String), (r5v4 java.lang.String) binds: [B:37:0x007d, B:35:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.ttcjpaysdk.code.common.nfc.NfcRouteData LIZIZ(android.content.Intent r8) {
        /*
            java.lang.String r0 = "intent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r1 = r8.getAction()
            java.lang.String r0 = "android.nfc.action.NDEF_DISCOVERED"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r5 = 0
            if (r0 == 0) goto L31
            android.nfc.NdefRecord r2 = LIZ(r8)     // Catch: java.lang.Throwable -> L90
            if (r2 == 0) goto L29
            byte[] r1 = r2.getType()     // Catch: java.lang.Throwable -> L90
            byte[] r0 = android.nfc.NdefRecord.RTD_URI     // Catch: java.lang.Throwable -> L90
            boolean r0 = java.util.Arrays.equals(r1, r0)     // Catch: java.lang.Throwable -> L90
            if (r0 == 0) goto L2b
            android.net.Uri r7 = r2.toUri()     // Catch: java.lang.Throwable -> L90
            goto L35
        L29:
            r0 = r5
            goto L2d
        L2b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L90
        L2d:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L90
            return r5
        L31:
            android.net.Uri r7 = r8.getData()
        L35:
            if (r7 == 0) goto La3
            java.lang.String r0 = "scheme"
            java.lang.String r0 = LIZJ(r7, r0)
            if (r0 == 0) goto L8e
            android.net.Uri r8 = android.net.Uri.parse(r0)
        L43:
            java.lang.String r2 = r7.getPath()
            java.lang.String r6 = ""
            if (r2 == 0) goto L54
            java.lang.String r1 = "/ulink"
            r0 = 2
            java.lang.String r1 = kotlin.text.StringsKt.substringAfter$default(r2, r1, r5, r0, r5)
            if (r1 != 0) goto L55
        L54:
            r1 = r6
        L55:
            java.lang.String r0 = "scene"
            java.lang.String r2 = LIZJ(r7, r0)
            if (r2 != 0) goto L5e
            r2 = r6
        L5e:
            java.lang.String r0 = "tid"
            java.lang.String r3 = LIZJ(r7, r0)
            if (r3 != 0) goto L67
            r3 = r6
        L67:
            if (r8 == 0) goto L71
            java.lang.String r0 = "action"
            java.lang.String r4 = LIZJ(r8, r0)
            if (r4 != 0) goto L74
        L71:
            r4 = r6
            if (r8 == 0) goto L7c
        L74:
            java.lang.String r0 = "bid"
            java.lang.String r5 = LIZJ(r8, r0)
            if (r5 != 0) goto L7f
        L7c:
            r5 = r6
            if (r8 == 0) goto L88
        L7f:
            java.lang.String r0 = "token"
            java.lang.String r0 = LIZJ(r8, r0)
            if (r0 == 0) goto L88
            r6 = r0
        L88:
            com.bytedance.ttcjpaysdk.code.common.nfc.NfcRouteData r0 = new com.bytedance.ttcjpaysdk.code.common.nfc.NfcRouteData
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
        L8e:
            r8 = r5
            goto L43
        L90:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.cjp.hos1.nfc.NfcDataHelper"
            java.lang.String r2 = "getFirstUriFromTag"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        La3:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C558630Loo.LIZIZ(android.content.Intent):com.bytedance.ttcjpaysdk.code.common.nfc.NfcRouteData");
    }

    public static String LIZJ(Uri uri, String str) {
        if (!uri.isHierarchical()) {
            return null;
        }
        return uri.getQueryParameter(str);
    }
}
