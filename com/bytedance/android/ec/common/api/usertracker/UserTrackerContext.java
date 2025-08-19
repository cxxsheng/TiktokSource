package com.bytedance.android.ec.common.api.usertracker;

import android.content.Context;
import androidx.fragment.app.DialogFragment;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class UserTrackerContext {
    public final Context LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final DialogFragment LIZLLL;
    public final JSONObject LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserTrackerContext)) {
            return false;
        }
        UserTrackerContext userTrackerContext = (UserTrackerContext) obj;
        return Intrinsics.areEqual(this.LIZ, userTrackerContext.LIZ) && Intrinsics.areEqual(this.LIZIZ, userTrackerContext.LIZIZ) && this.LIZJ == userTrackerContext.LIZJ && Intrinsics.areEqual(this.LIZLLL, userTrackerContext.LIZLLL) && Intrinsics.areEqual(this.LJ, userTrackerContext.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        DialogFragment dialogFragment = this.LIZLLL;
        int iHashCode2 = (iHashCode + (dialogFragment == null ? 0 : dialogFragment.hashCode())) * 31;
        JSONObject jSONObject = this.LJ;
        return iHashCode2 + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserTrackerContext(context=");
        sb.append(this.LIZ);
        sb.append(", pageId=");
        sb.append(this.LIZIZ);
        sb.append(", canShowPendant=");
        sb.append(this.LIZJ);
        sb.append(", pendantDialogFragment=");
        sb.append(this.LIZLLL);
        sb.append(", pendantMargin=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getCanShowPendant() {
        return this.LIZJ;
    }

    public final Context getContext() {
        return this.LIZ;
    }

    public final String getPageId() {
        return this.LIZIZ;
    }

    public final DialogFragment getPendantDialogFragment() {
        return this.LIZLLL;
    }

    public final JSONObject getPendantMargin() {
        return this.LJ;
    }

    public UserTrackerContext(Context context, String pageId, boolean z, DialogFragment dialogFragment, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        this.LIZ = context;
        this.LIZIZ = pageId;
        this.LIZJ = z;
        this.LIZLLL = dialogFragment;
        this.LJ = jSONObject;
    }
}
