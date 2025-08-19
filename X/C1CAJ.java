package X;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.support.v4.media.session.MediaSessionCompat;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;

/* renamed from: X.1CAJ, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CAJ extends TransmitHandler {
    public final WeakReference<C1CAK> r;
    public WeakReference<Messenger> s;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LJI(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public C1CAJ(C1CAK c1cak) {
        this.r = new WeakReference<>(c1cak);
    }

    public final void LJI(Message message) {
        WeakReference<Messenger> weakReference = this.s;
        if (weakReference != null && weakReference.get() != null && this.r.get() != null) {
            Bundle data = message.getData();
            MediaSessionCompat.LIZ(data);
            C1CAK c1cak = this.r.get();
            Messenger messenger = this.s.get();
            try {
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            Bundle bundle = data.getBundle("data_options");
                            MediaSessionCompat.LIZ(bundle);
                            MediaSessionCompat.LIZ(data.getBundle("data_notify_children_changed_options"));
                            String string = data.getString("data_media_item_id");
                            data.getParcelableArrayList("data_media_item_list");
                            c1cak.LIZIZ(messenger, string, bundle);
                            return;
                        }
                        return;
                    }
                    c1cak.LIZ();
                    return;
                }
                MediaSessionCompat.LIZ(data.getBundle("data_root_hints"));
                data.getString("data_media_item_id");
                data.getParcelable("data_media_session_token");
                c1cak.onServiceConnected();
            } catch (BadParcelableException unused) {
                if (message.what == 1) {
                    c1cak.LIZ();
                }
            }
        }
    }
}
