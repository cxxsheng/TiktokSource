package X;

import com.google.gson.JsonParseException;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.local.JSONParseException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import java.util.concurrent.ExecutionException;

/* renamed from: X.0jdO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292670jdO {
    public static ApiException LIZ(ExecutionException executionException) throws Throwable {
        Throwable cause = executionException.getCause();
        if (cause instanceof ApiServerException) {
            return (ApiException) cause;
        }
        if (cause instanceof JsonParseException) {
            return new JSONParseException(cause);
        }
        throw cause;
    }
}
