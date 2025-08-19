package X;

import android.media.browse.MediaBrowser;
import android.os.Parcel;
import android.service.media.MediaBrowserService;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1CEn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2231261CEn<T> {
    public final MediaBrowserService.Result LIZ;

    public C2231261CEn(MediaBrowserService.Result result) {
        this.LIZ = result;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(T t2) {
        ArrayList arrayList = null;
        if (t2 instanceof List) {
            MediaBrowserService.Result result = this.LIZ;
            List<Parcel> list = (List) t2;
            if (list != null) {
                arrayList = new ArrayList();
                for (Parcel parcel : list) {
                    parcel.setDataPosition(0);
                    arrayList.add(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
                    parcel.recycle();
                }
            }
            result.sendResult(arrayList);
            return;
        }
        if (t2 instanceof Parcel) {
            Parcel parcel2 = (Parcel) t2;
            parcel2.setDataPosition(0);
            this.LIZ.sendResult(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel2));
            parcel2.recycle();
            return;
        }
        this.LIZ.sendResult(null);
    }
}
