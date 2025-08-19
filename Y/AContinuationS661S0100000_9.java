package Y;

import X.C1279090jHU;
import X.C1406460mav;
import X.InterfaceC414700G7t;
import X.InterfaceC429390Glq;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.group.model.GenerateGroupIdResponse;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.effectmanager.common.exception.StatusCodeException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class AContinuationS661S0100000_9 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            case 7:
                return then$7(this, task);
            case 8:
                return then$8(this, task);
            case 9:
                return then$9(this, task);
            case 10:
                return then$10(this, task);
            default:
                return null;
        }
    }

    public AContinuationS661S0100000_9(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$6(AContinuationS661S0100000_9 aContinuationS661S0100000_9, Task task) {
        ((Function1) aContinuationS661S0100000_9.l0).invoke(task.getResult());
        return Unit.INSTANCE;
    }

    public static final Object then$8(AContinuationS661S0100000_9 aContinuationS661S0100000_9, Task task) {
        ((InterfaceC429390Glq) aContinuationS661S0100000_9.l0).LIZ();
        return null;
    }

    public static final Object then$4(AContinuationS661S0100000_9 aContinuationS661S0100000_9, Task task) {
        Object result;
        if (!task.isCancelled() && !task.isFaulted() && (result = task.getResult()) != null) {
            ((Function1) aContinuationS661S0100000_9.l0).invoke(result);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$7(AContinuationS661S0100000_9 aContinuationS661S0100000_9, Task task) {
        if (task.isCompleted() && !task.isFaulted() && !task.isCancelled()) {
            ((Function1) aContinuationS661S0100000_9.l0).invoke(task.getResult());
        }
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS661S0100000_9 aContinuationS661S0100000_9, Task task) {
        if (task != null) {
            InterfaceC414700G7t interfaceC414700G7t = (InterfaceC414700G7t) aContinuationS661S0100000_9.l0;
            if (task.getError() == null && !task.isFaulted() && !task.isCancelled()) {
                interfaceC414700G7t.onSuccess();
            } else {
                interfaceC414700G7t.onFail(-1, null);
                return null;
            }
        }
        return null;
    }

    public static final Object then$2(AContinuationS661S0100000_9 aContinuationS661S0100000_9, Task task) {
        if (task.isCompleted() && !TextUtils.isEmpty((CharSequence) task.getResult())) {
            C1279090jHU c1279090jHU = (C1279090jHU) aContinuationS661S0100000_9.l0;
            Object result = task.getResult();
            Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
            return c1279090jHU.LIZIZ((String) result);
        }
        return ((C1279090jHU) aContinuationS661S0100000_9.l0).LIZIZ("null");
    }

    public static final Object then$3(AContinuationS661S0100000_9 aContinuationS661S0100000_9, Task task) {
        Aweme aweme = (Aweme) task.getResult();
        if (!task.isFaulted() && aweme != null) {
            ((C1406460mav) aContinuationS661S0100000_9.l0).f.setValue(aweme);
            AwemeService.LJIJI().LLIIIZ(aweme);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$5(AContinuationS661S0100000_9 aContinuationS661S0100000_9, Task task) {
        if (task.isCompleted() && task.getResult() != null) {
            long jLJJLIIIJLJLI = ((GenerateGroupIdResponse) task.getResult()).LJJLIIIJLJLI();
            if (jLJJLIIIJLJLI > 0) {
                Function1 function1 = (Function1) aContinuationS661S0100000_9.l0;
                if (function1 != null) {
                    function1.invoke(String.valueOf(jLJJLIIIJLJLI));
                }
            } else {
                Function1 function12 = (Function1) aContinuationS661S0100000_9.l0;
                if (function12 != null) {
                    function12.invoke(null);
                    return null;
                }
            }
        } else {
            Function1 function13 = (Function1) aContinuationS661S0100000_9.l0;
            if (function13 != null) {
                function13.invoke(null);
                return null;
            }
        }
        return null;
    }

    public static final Object then$0(AContinuationS661S0100000_9 aContinuationS661S0100000_9, Task task) {
        if (task != null) {
            InterfaceC414700G7t interfaceC414700G7t = (InterfaceC414700G7t) aContinuationS661S0100000_9.l0;
            if (task.getError() == null && !task.isFaulted() && !task.isCancelled()) {
                interfaceC414700G7t.onSuccess();
            } else {
                if (task.getError() instanceof ApiServerException) {
                    Exception error = task.getError();
                    Intrinsics.checkNotNull(error, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException");
                    int errorCode = ((ApiException) error).getErrorCode();
                    Exception error2 = task.getError();
                    Intrinsics.checkNotNull(error2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException");
                    interfaceC414700G7t.onFail(errorCode, ((ApiServerException) error2).getErrorMsg());
                    return null;
                }
                interfaceC414700G7t.onFail(-1, null);
                return null;
            }
        }
        return null;
    }

    public static final Object then$10(AContinuationS661S0100000_9 aContinuationS661S0100000_9, Task task) {
        int statusCode;
        String message;
        if (!task.isCancelled() && !task.isFaulted()) {
            return Task.forResult(task.getResult());
        }
        if (task.isFaulted() && task.getError() != null) {
            if (task.getError() instanceof StatusCodeException) {
                StatusCodeException statusCodeException = (StatusCodeException) task.getError();
                statusCodeException.getStatusCode();
                statusCode = statusCodeException.getStatusCode();
                message = task.getError().getMessage();
            } else {
                if (task.getError() instanceof com.ss.ugc.effectplatform.exception.StatusCodeException) {
                    com.ss.ugc.effectplatform.exception.StatusCodeException statusCodeException2 = (com.ss.ugc.effectplatform.exception.StatusCodeException) task.getError();
                    statusCodeException2.getStatusCode();
                    statusCode = statusCodeException2.getStatusCode();
                    message = task.getError().getMessage();
                }
                CreativeStyleToastFactory.LIZJ((Activity) aContinuationS661S0100000_9.l0, task.getError().getMessage());
            }
            if (-1 != statusCode && message != null) {
                switch (statusCode) {
                    case 2002:
                    case 2004:
                        message = ((Activity) aContinuationS661S0100000_9.l0).getString(R.string.__res_0x7f112a8a);
                        break;
                    case 2003:
                        message = ((Activity) aContinuationS661S0100000_9.l0).getString(R.string.__res_0x7f112472);
                        break;
                    case 2006:
                        message = ((Activity) aContinuationS661S0100000_9.l0).getString(R.string.__res_0x7f11b52a);
                        break;
                }
                CreativeStyleToastFactory.LIZJ((Activity) aContinuationS661S0100000_9.l0, message);
            } else {
                CreativeStyleToastFactory.LIZJ((Activity) aContinuationS661S0100000_9.l0, task.getError().getMessage());
            }
        }
        return Task.forResult(new Bundle());
    }

    public static final Object then$9(AContinuationS661S0100000_9 aContinuationS661S0100000_9, Task task) {
        int statusCode;
        String message;
        if (!task.isCancelled() && !task.isFaulted()) {
            return Task.forResult(task.getResult());
        }
        if (task.isFaulted() && task.getError() != null) {
            if (task.getError() instanceof StatusCodeException) {
                StatusCodeException statusCodeException = (StatusCodeException) task.getError();
                statusCodeException.getStatusCode();
                statusCode = statusCodeException.getStatusCode();
                message = task.getError().getMessage();
            } else {
                if (task.getError() instanceof com.ss.ugc.effectplatform.exception.StatusCodeException) {
                    com.ss.ugc.effectplatform.exception.StatusCodeException statusCodeException2 = (com.ss.ugc.effectplatform.exception.StatusCodeException) task.getError();
                    statusCodeException2.getStatusCode();
                    statusCode = statusCodeException2.getStatusCode();
                    message = task.getError().getMessage();
                }
                CreativeStyleToastFactory.LIZJ((Activity) aContinuationS661S0100000_9.l0, task.getError().getMessage());
            }
            if (-1 != statusCode && message != null) {
                switch (statusCode) {
                    case 2002:
                    case 2004:
                        message = ((Activity) aContinuationS661S0100000_9.l0).getString(R.string.__res_0x7f112a8a);
                        break;
                    case 2003:
                        message = ((Activity) aContinuationS661S0100000_9.l0).getString(R.string.__res_0x7f112472);
                        break;
                    case 2006:
                        message = ((Activity) aContinuationS661S0100000_9.l0).getString(R.string.__res_0x7f11b52a);
                        break;
                }
                CreativeStyleToastFactory.LIZJ((Activity) aContinuationS661S0100000_9.l0, message);
            } else {
                CreativeStyleToastFactory.LIZJ((Activity) aContinuationS661S0100000_9.l0, task.getError().getMessage());
            }
        }
        return Task.forResult(new Bundle());
    }
}
