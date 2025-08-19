package X;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.v4.media.MediaBrowserCompat;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1CAP, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CAP implements C1CAQ {
    public final Messenger LIZ;

    public final IBinder LIZ() {
        return this.LIZ.getBinder();
    }

    public C1CAP(Messenger messenger) {
        this.LIZ = messenger;
    }

    public final void LIZJ(int i, Bundle bundle) throws RemoteException {
        Message messageObtain = Message.obtain();
        messageObtain.what = i;
        messageObtain.arg1 = 2;
        messageObtain.setData(bundle);
        AsyncStackHandler.send(this.LIZ, messageObtain);
    }

    public final void LIZIZ(String str, List<MediaBrowserCompat.MediaItem> list, Bundle bundle, Bundle bundle2) throws RemoteException {
        ArrayList<? extends Parcelable> arrayList;
        Bundle bundle3 = new Bundle();
        bundle3.putString("data_media_item_id", str);
        bundle3.putBundle("data_options", bundle);
        bundle3.putBundle("data_notify_children_changed_options", bundle2);
        if (list != null) {
            if (list instanceof ArrayList) {
                arrayList = (ArrayList) list;
            } else {
                arrayList = new ArrayList<>(list);
            }
            bundle3.putParcelableArrayList("data_media_item_list", arrayList);
        }
        LIZJ(3, bundle3);
    }
}
