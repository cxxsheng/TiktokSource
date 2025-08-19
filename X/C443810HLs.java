package X;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.push.PushBody;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HLs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443810HLs extends BaseJson {
    public final int a;
    public final long b;
    public final long c;
    public final long d;
    public final boolean e;
    public final boolean f;
    public String g;
    public PushBody h;

    public final PushBody LJJ() {
        if (this.h == null) {
            try {
                this.h = new PushBody(new JSONObject(this.g));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.pus.PushNotificationMessage", "getPushBody", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return this.h;
    }

    public final ContentValues LJJI() {
        PushBody pushBody;
        ContentValues contentValues = new ContentValues();
        contentValues.put("message_id", Long.valueOf(this.b));
        contentValues.put("arrive_time", Long.valueOf(this.c));
        contentValues.put("client_intelligence_expire_time", Long.valueOf(this.d));
        contentValues.put("sender", Integer.valueOf(this.a));
        contentValues.put("handle_by_sdk", Integer.valueOf(this.e ? 1 : 0));
        contentValues.put("has_been_shown", Integer.valueOf(this.f ? 1 : 0));
        if (TextUtils.isEmpty(this.g) && (pushBody = this.h) != null) {
            this.g = pushBody.LIZIZ();
        }
        contentValues.put("push_body", this.g);
        return contentValues;
    }

    public C443810HLs(Cursor cursor) {
        boolean z;
        this.b = cursor.getLong(0);
        this.c = cursor.getLong(1);
        this.d = cursor.getLong(2);
        this.a = cursor.getInt(3);
        if (cursor.getInt(4) == 1) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.f = cursor.getInt(5) == 1;
        String string = cursor.getString(6);
        this.g = string;
        if (!TextUtils.isEmpty(string)) {
            try {
                this.h = new PushBody(new JSONObject(this.g));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.pus.PushNotificationMessage", "<i", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                this.h = null;
            }
        }
    }

    public C443810HLs(int i, long j, long j2, long j3, String str, boolean z) {
        this.a = i;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = z;
        this.f = false;
        this.g = str;
    }
}
