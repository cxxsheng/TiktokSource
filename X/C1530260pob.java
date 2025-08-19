package X;

import android.graphics.Typeface;
import com.bytedance.ies.bullet.preloadv2.cache.PreloadItem;
import com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1530260pob extends PreloadItem {
    public final PreloadResourceType LJIJJLI;
    public Typeface LJIL;

    @Override // com.bytedance.ies.bullet.preloadv2.cache.PreloadItem
    public final void LIZIZ() {
        this.LJIL = null;
    }

    @Override // com.bytedance.ies.bullet.preloadv2.cache.PreloadItem
    public final PreloadResourceType LIZJ() {
        return this.LJIJJLI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1530260pob(JSONObject jsonObject) {
        super(jsonObject);
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        this.LJIJJLI = PreloadResourceType.Font;
    }
}
