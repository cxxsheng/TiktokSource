package X;

import android.app.Activity;
import android.view.DragAndDropPermissions;
import android.view.DragEvent;

/* renamed from: X.1E8R, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1E8R {
    public static void LIZ(DragAndDropPermissions dragAndDropPermissions) {
        dragAndDropPermissions.release();
    }

    public static DragAndDropPermissions LIZIZ(Activity activity, DragEvent dragEvent) {
        return activity.requestDragAndDropPermissions(dragEvent);
    }
}
