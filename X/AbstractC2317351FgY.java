package X;

/* renamed from: X.1FgY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2317351FgY<T> {
    public abstract T getResponseData();

    public abstract String getResponseMessage();

    public abstract int getStatusCode();

    public boolean verifySign() {
        return true;
    }

    public final boolean checkStatusCode() {
        if (getStatusCode() == 0) {
            return true;
        }
        return false;
    }

    public boolean checkValue() {
        if (getResponseData() != null) {
            return true;
        }
        return false;
    }
}
