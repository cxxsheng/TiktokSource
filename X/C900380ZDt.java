package X;

import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.stream.MalformedJsonException;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ZDt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C900380ZDt {
    public final ChallengeDetailParam LIZ;
    public final int LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public String LJIIZILJ;
    public int LJIJ;
    public int LJIJI;
    public String LJIJJ;

    public final void LIZLLL() {
        if (Intrinsics.areEqual(this, C900400ZDv.LIZIZ)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this.LIZJ;
        this.LJFF = j;
        this.LJIIIIZZ = jCurrentTimeMillis - this.LJ;
        this.LJII = j - this.LJI;
    }

    public final void LIZ() throws JSONException {
        if (Intrinsics.areEqual(this, C900400ZDv.LIZIZ)) {
            return;
        }
        ChallengeDetailParam detailParam = this.LIZ;
        int i = this.LIZIZ;
        Intrinsics.checkNotNullParameter(detailParam, "detailParam");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(detailParam.getCid());
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        Map<String, C900380ZDt> map = C900400ZDv.LIZ;
        C900380ZDt c900380ZDt = (C900380ZDt) ((LinkedHashMap) map).get(strRelease);
        if (c900380ZDt != null && c900380ZDt.LIZJ != 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("cost", String.valueOf(c900380ZDt.LJFF));
            linkedHashMap.put("client_cost", String.valueOf(c900380ZDt.LJII));
            linkedHashMap.put("timing_total", String.valueOf(c900380ZDt.LJI));
            linkedHashMap.put("view_draw_cost", String.valueOf(c900380ZDt.LJIIIIZZ));
            linkedHashMap.put("status", String.valueOf(c900380ZDt.LJIJ));
            linkedHashMap.put("error_code", String.valueOf(c900380ZDt.LJIJI));
            linkedHashMap.put("error_desc", String.valueOf(c900380ZDt.LJIJJ));
            linkedHashMap.put("tab_name", c900380ZDt.LJIIIZ);
            linkedHashMap.put("topic_id", c900380ZDt.LJIIJ);
            linkedHashMap.put("topic_name", c900380ZDt.LJIIJJI);
            linkedHashMap.put("topic_style", String.valueOf(c900380ZDt.LJIIL));
            linkedHashMap.put("request_count", String.valueOf(c900380ZDt.LJIILLIIL));
            linkedHashMap.put("card_count", String.valueOf(c900380ZDt.LJIILIIL));
            linkedHashMap.put("shown_item_count", String.valueOf(c900380ZDt.LJIILJJIL));
            linkedHashMap.put("shown_lynx_count", String.valueOf(c900380ZDt.LJIILL));
            linkedHashMap.put("log_pb", c900380ZDt.LJIIZILJ);
            JSONObject jSONObject = new JSONObject();
            C0YR2.LIZ(linkedHashMap, jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            C0YR2.LIZ(linkedHashMap, jSONObject2);
            C1185030gpm.LIZJ("topic_trigger_refresh_monitor", jSONObject, jSONObject2, null);
            map.remove(strRelease);
        }
    }

    public final void LIZIZ(FeedModel feedModel) {
        if (Intrinsics.areEqual(this, C900400ZDv.LIZIZ)) {
            return;
        }
        if (feedModel == null) {
            this.LJIJ = 4;
            return;
        }
        if (feedModel.getErrorCode() > 0) {
            this.LJIJ = 5;
            this.LJIJI = feedModel.getErrorCode();
            this.LJIJJ = feedModel.getMessage();
        } else {
            this.LJIJ = 0;
            this.LJIJJ = feedModel.getMessage();
        }
    }

    public final void LIZJ(Throwable th) throws JSONException {
        Class<?> cls;
        String message;
        if (Intrinsics.areEqual(this, C900400ZDv.LIZIZ)) {
            return;
        }
        Intrinsics.checkNotNullParameter(this, "event");
        if (th instanceof NetworkNotAvailabeException) {
            this.LJIJ = 2;
            this.LJIJI = 1;
            this.LJIJJ = th.getMessage();
        } else if (th instanceof CronetIOException) {
            CronetIOException cronetIOException = (CronetIOException) th;
            int statusCode = cronetIOException.getStatusCode();
            if (statusCode > 0) {
                this.LJIJ = 3;
                this.LJIJI = statusCode;
            } else {
                this.LJIJ = 2;
                this.LJIJI = 100;
            }
            String message2 = cronetIOException.getMessage();
            if (message2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('(');
                sb.append(statusCode);
                sb.append(')');
                String strSubstring = message2.substring(0, RangesKt___RangesKt.coerceAtMost(message2.length(), 100));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(strSubstring);
                this.LJIJJ = StringBuilderCache.release(sb);
                if (StringsKt__StringsKt.contains$default((CharSequence) message2, (CharSequence) "PROXY_CONNECTION_FAILED", false, 2, (Object) null)) {
                    this.LJIJI = 2;
                } else if (StringsKt__StringsKt.contains$default((CharSequence) message2, (CharSequence) "HTTP2_PROTOCOL_ERROR", false, 2, (Object) null)) {
                    this.LJIJI = 3;
                } else if (StringsKt__StringsKt.contains$default((CharSequence) message2, (CharSequence) "TTNET_APP_TIMED_OUT", false, 2, (Object) null)) {
                    this.LJIJI = 4;
                }
            }
        } else {
            if (th != null) {
                cls = th.getClass();
            } else {
                cls = null;
            }
            if (Intrinsics.areEqual(cls, IOException.class)) {
                String message3 = th.getMessage();
                if (message3 != null) {
                    if (StringsKt__StringsKt.contains$default((CharSequence) message3, (CharSequence) "missing CR", false, 2, (Object) null)) {
                        this.LJIJ = 4;
                        this.LJIJI = 3;
                    } else if (StringsKt__StringsKt.contains$default((CharSequence) message3, (CharSequence) "Premature EOF", false, 2, (Object) null)) {
                        this.LJIJ = 4;
                        this.LJIJI = 2;
                    } else {
                        this.LJIJ = 2;
                        this.LJIJI = 101;
                    }
                }
                this.LJIJJ = th.getMessage();
            } else if (th instanceof MalformedJsonException) {
                this.LJIJ = 4;
                this.LJIJI = 1;
                this.LJIJJ = th.getMessage();
            } else if (th instanceof ApiServerException) {
                this.LJIJ = 5;
                ApiException apiException = (ApiException) th;
                this.LJIJI = apiException.getErrorCode();
                this.LJIJJ = apiException.getMessage();
            } else {
                this.LJIJ = 0;
                if (th != null && (message = th.getMessage()) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(th.getClass().getName());
                    sb2.append('(');
                    String strSubstring2 = message.substring(0, RangesKt___RangesKt.coerceAtMost(message.length(), 100));
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    sb2.append(strSubstring2);
                    sb2.append(')');
                    String strRelease = StringBuilderCache.release(sb2);
                    this.LJIJJ = strRelease;
                    if (StringsKt__StringsKt.contains$default((CharSequence) strRelease, (CharSequence) "TTNET_APP_TIMED_OUT", false, 2, (Object) null)) {
                        this.LJIJ = 4;
                    }
                }
            }
        }
        LIZ();
    }

    public C900380ZDt(ChallengeDetailParam detailParam, int i) {
        Intrinsics.checkNotNullParameter(detailParam, "detailParam");
        this.LIZ = detailParam;
        this.LIZIZ = i;
        this.LJIJ = -1;
    }
}
