package X;

import android.net.Uri;
import com.bytedance.ies.bullet.preloadv2.cache.ByteArrayPreloadItem;
import com.bytedance.ies.bullet.preloadv2.cache.ImagePreloadItem;
import com.bytedance.ies.bullet.preloadv2.cache.PreloadItem;
import com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType;
import com.bytedance.ies.bullet.preloadv2.cache.TemplatePreloadItem;
import com.bytedance.ies.bullet.preloadv2.utils.PreloadLogger;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0poY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1530230poY {
    public static final C1530210poW LJFF = new C1530210poW();
    public static final ConcurrentHashMap<Uri, C1530230poY> LJI = new ConcurrentHashMap<>();
    public final long LIZ;
    public final List<PreloadItem> LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;

    public C1530230poY() {
        this.LIZ = System.currentTimeMillis() + 1800000;
        this.LIZIZ = new ArrayList();
    }

    public C1530230poY(JSONObject json) {
        PreloadItem preloadItem;
        Intrinsics.checkNotNullParameter(json, "json");
        this.LIZ = System.currentTimeMillis() + 1800000;
        this.LIZIZ = new ArrayList();
        this.LIZJ = json.optBoolean("disableTemplate", false);
        this.LIZLLL = json.optBoolean("decodeTemplate", false);
        this.LJ = json.optBoolean("preCodeCache", false);
        JSONArray jSONArrayOptJSONArray = json.optJSONArray("preloadItems");
        if (jSONArrayOptJSONArray == null) {
            return;
        }
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            final JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            String strOptString = jSONObjectOptJSONObject.optString("type");
            if (Intrinsics.areEqual(strOptString, PreloadResourceType.Template.getTag())) {
                preloadItem = new TemplatePreloadItem(jSONObjectOptJSONObject);
            } else if (Intrinsics.areEqual(strOptString, PreloadResourceType.Image.getTag())) {
                preloadItem = new ImagePreloadItem(jSONObjectOptJSONObject);
            } else if (Intrinsics.areEqual(strOptString, PreloadResourceType.Redirect.getTag())) {
                preloadItem = new PreloadItem(jSONObjectOptJSONObject);
            } else if (Intrinsics.areEqual(strOptString, PreloadResourceType.Font.getTag())) {
                preloadItem = new C1530260pob(jSONObjectOptJSONObject);
            } else if (Intrinsics.areEqual(strOptString, PreloadResourceType.ExternalJs.getTag())) {
                preloadItem = new ByteArrayPreloadItem(jSONObjectOptJSONObject) { // from class: X.0poe
                    public final PreloadResourceType LJJIFFI;

                    @Override // com.bytedance.ies.bullet.preloadv2.cache.ByteArrayPreloadItem, com.bytedance.ies.bullet.preloadv2.cache.PreloadItem
                    public final PreloadResourceType LIZJ() {
                        return this.LJJIFFI;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(jSONObjectOptJSONObject);
                        Intrinsics.checkNotNullParameter(jSONObjectOptJSONObject, "jsonObject");
                        this.LJJIFFI = PreloadResourceType.ExternalJs;
                    }
                };
            } else if (Intrinsics.areEqual(strOptString, PreloadResourceType.DynamicComponent.getTag())) {
                preloadItem = new ByteArrayPreloadItem(jSONObjectOptJSONObject) { // from class: X.0pod
                    public final PreloadResourceType LJJIFFI;

                    @Override // com.bytedance.ies.bullet.preloadv2.cache.ByteArrayPreloadItem, com.bytedance.ies.bullet.preloadv2.cache.PreloadItem
                    public final PreloadResourceType LIZJ() {
                        return this.LJJIFFI;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(jSONObjectOptJSONObject);
                        Intrinsics.checkNotNullParameter(jSONObjectOptJSONObject, "jsonObject");
                        this.LJJIFFI = PreloadResourceType.DynamicComponent;
                    }
                };
            } else if (Intrinsics.areEqual(strOptString, PreloadResourceType.Lottie.getTag())) {
                preloadItem = new PreloadItem(jSONObjectOptJSONObject) { // from class: X.0poc
                    public final PreloadResourceType LJIJJLI;
                    public final int LJIL;

                    @Override // com.bytedance.ies.bullet.preloadv2.cache.PreloadItem
                    public final PreloadResourceType LIZJ() {
                        return this.LJIJJLI;
                    }

                    @Override // com.bytedance.ies.bullet.preloadv2.cache.PreloadItem
                    public final int LJ() {
                        return this.LJIL;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(jSONObjectOptJSONObject);
                        Intrinsics.checkNotNullParameter(jSONObjectOptJSONObject, "jsonObject");
                        this.LJIJJLI = PreloadResourceType.Lottie;
                        this.LJIL = 1;
                    }
                };
            } else {
                preloadItem = new PreloadItem(jSONObjectOptJSONObject);
            }
            if (preloadItem.LIZ()) {
                ((ArrayList) this.LIZIZ).add(preloadItem);
            } else {
                PreloadLogger.INSTANCE.i("invalid preload config checked");
            }
        }
    }
}
