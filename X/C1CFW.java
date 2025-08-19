package X;

import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.1CFW, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CFW extends TransmitHandler {
    public boolean r;
    public final /* synthetic */ C1CFV s;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LJI(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public final void LJI(Message message) {
        if (!this.r) {
        }
        switch (message.what) {
            case 1:
                Bundle data = message.getData();
                MediaSessionCompat.LIZ(data);
                this.s.onSessionEvent((String) message.obj, data);
                break;
            case 2:
                this.s.LIZIZ((PlaybackStateCompat) message.obj);
                break;
            case 3:
                this.s.LIZ((MediaMetadataCompat) message.obj);
                break;
            case 4:
                this.s.getClass();
                break;
            case 5:
                this.s.getClass();
                break;
            case 6:
                this.s.getClass();
                break;
            case 7:
                MediaSessionCompat.LIZ((Bundle) message.obj);
                this.s.getClass();
                break;
            case 8:
                this.s.getClass();
                break;
            case 9:
                C1CFV c1cfv = this.s;
                ((Integer) message.obj).intValue();
                c1cfv.getClass();
                break;
            case 11:
                C1CFV c1cfv2 = this.s;
                ((Boolean) message.obj).booleanValue();
                c1cfv2.getClass();
                break;
            case 12:
                C1CFV c1cfv3 = this.s;
                ((Integer) message.obj).intValue();
                c1cfv3.getClass();
                break;
            case 13:
                this.s.getClass();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1CFW(C1CFV c1cfv, Looper looper) {
        super(looper);
        this.s = c1cfv;
    }
}
