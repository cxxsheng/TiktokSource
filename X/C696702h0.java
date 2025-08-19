package X;

import android.os.Message;

/* renamed from: X.02h0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C696702h0 {
    public static String LIZ(Message message) {
        StringBuilder sb = new StringBuilder("{");
        if (message.getCallback() != null) {
            sb.append(" c=");
            sb.append(message.getCallback().getClass().getName());
        } else {
            sb.append(" what=");
            sb.append(message.what);
        }
        if (message.arg1 != 0) {
            sb.append(" arg1=");
            sb.append(message.arg1);
        }
        if (message.arg2 != 0) {
            sb.append(" arg2=");
            sb.append(message.arg2);
        }
        if (message.obj != null) {
            sb.append(" obj=");
            sb.append(message.obj);
        }
        if (message.getTarget() != null) {
            sb.append(" t=");
            sb.append(message.getTarget());
            sb.append("@");
            sb.append(message.getTarget().hashCode());
        }
        sb.append(" }");
        return sb.toString();
    }
}
