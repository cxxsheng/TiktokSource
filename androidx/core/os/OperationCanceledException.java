package androidx.core.os;

/* loaded from: classes6.dex */
public class OperationCanceledException extends RuntimeException {
    public OperationCanceledException() {
        this(null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public OperationCanceledException(String str) {
        if (str != null) {
            str.toString();
        } else {
            str = "The operation has been canceled.";
        }
        super(str);
    }
}
