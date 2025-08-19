package com.bytedance.android.livesdk.chatroom.widget.quickshot;

import android.graphics.Bitmap;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class QuickShotParam {
    public final View LIZ;
    public final Bitmap LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QuickShotParam)) {
            return false;
        }
        QuickShotParam quickShotParam = (QuickShotParam) obj;
        return Intrinsics.areEqual(this.LIZ, quickShotParam.LIZ) && Intrinsics.areEqual(this.LIZIZ, quickShotParam.LIZIZ) && Intrinsics.areEqual(this.LIZJ, quickShotParam.LIZJ) && this.LIZLLL == quickShotParam.LIZLLL;
    }

    public final int hashCode() {
        View view = this.LIZ;
        int iHashCode = (view == null ? 0 : view.hashCode()) * 31;
        Bitmap bitmap = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (bitmap != null ? bitmap.hashCode() : 0)) * 31) + this.LIZJ.hashCode()) * 31;
        long j = this.LIZLLL;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QuickShotParam(triggerView=");
        sb.append(this.LIZ);
        sb.append(", shareBitmap=");
        sb.append(this.LIZIZ);
        sb.append(", localPath=");
        sb.append(this.LIZJ);
        sb.append(", clickTime=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getClickTime() {
        return this.LIZLLL;
    }

    public final String getLocalPath() {
        return this.LIZJ;
    }

    public final Bitmap getShareBitmap() {
        return this.LIZIZ;
    }

    public final View getTriggerView() {
        return this.LIZ;
    }

    public QuickShotParam(View view, Bitmap bitmap, String localPath, long j) {
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        this.LIZ = view;
        this.LIZIZ = bitmap;
        this.LIZJ = localPath;
        this.LIZLLL = j;
    }
}
