package bytedance.jvm.time.temporal;

import bytedance.jvm.time.DateTimeException;

/* loaded from: classes49.dex */
public class UnsupportedTemporalTypeException extends DateTimeException {
    public static final long serialVersionUID = -6158898438688206006L;

    public UnsupportedTemporalTypeException(String str) {
        super(str);
    }

    public UnsupportedTemporalTypeException(String str, Throwable th) {
        super(str, th);
    }
}
