package X;

import android.graphics.Bitmap;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.0vQa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1746010vQa {
    public static boolean LIZJ;
    public AbsIMStoryTypeViewHolder LIZ;
    public final HashMap<String, AbsIMStoryTypeViewHolder> LIZIZ = new HashMap<>();

    public final void LIZLLL() {
        AbsIMStoryTypeViewHolder absIMStoryTypeViewHolder = this.LIZ;
        if (absIMStoryTypeViewHolder != null) {
            absIMStoryTypeViewHolder.LJIIJJI();
        }
    }

    public final void LJ() {
        AbsIMStoryTypeViewHolder absIMStoryTypeViewHolder = this.LIZ;
        if (absIMStoryTypeViewHolder != null) {
            absIMStoryTypeViewHolder.LJIIL();
        }
    }

    public final void LJFF() {
        AbsIMStoryTypeViewHolder absIMStoryTypeViewHolder = this.LIZ;
        if (absIMStoryTypeViewHolder != null) {
            absIMStoryTypeViewHolder.unBind();
        }
    }

    public final boolean LIZ() {
        AbsIMStoryTypeViewHolder absIMStoryTypeViewHolder = this.LIZ;
        if (absIMStoryTypeViewHolder != null) {
            return absIMStoryTypeViewHolder.LIZJ();
        }
        return false;
    }

    public final void LIZJ() {
        LIZJ = false;
        Iterator<Map.Entry<String, AbsIMStoryTypeViewHolder>> it = this.LIZIZ.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onDestroy();
        }
        this.LIZIZ.clear();
        this.LIZ = null;
    }

    public static boolean LIZIZ(Message message) {
        Object localCache = message.getLocalCache(10001);
        if ((localCache instanceof Bitmap) && localCache != null) {
            Object localCache2 = message.getLocalCache(BuildConfig.VERSION_CODE);
            if ((localCache2 instanceof Bitmap) && localCache2 != null) {
                return false;
            }
            return true;
        }
        return true;
    }
}
