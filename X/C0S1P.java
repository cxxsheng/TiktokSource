package X;

import android.graphics.Color;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLEStyText;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0S1P, reason: invalid class name */
/* loaded from: classes10.dex */
public class C0S1P extends BaseStickerParams {
    public static final /* synthetic */ KProperty<Object>[] d;
    public String a;
    public final C0O3B b;
    public NLEStyText c;

    public C0S1P() {
        this(null);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C0S1P.class, "color", "getColor()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        d = new KProperty[]{mutablePropertyReference1Impl};
    }

    public final void LIZ(int i) {
        setValue(this, d[0], Integer.valueOf(i));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0O3B] */
    public C0S1P(String str) {
        super(BaseStickerParams.Type.TEXT);
        this.a = str;
        final int i = -1;
        this.b = new ObservableProperty<Integer>(i) { // from class: X.0O3B
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                int iIntValue = num2.intValue();
                num.intValue();
                String str2 = this.a;
                if (str2 == null || str2.length() == 0) {
                    this.a = "{}";
                }
                C0S1P c0s1p = this;
                JSONObject jSONObject = new JSONObject(this.a);
                this.getClass();
                List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(Color.red(iIntValue)), Integer.valueOf(Color.green(iIntValue)), Integer.valueOf(Color.blue(iIntValue)), Integer.valueOf(Color.alpha(iIntValue))});
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
                Iterator it = listListOf.iterator();
                while (it.hasNext()) {
                    arrayList.add(Double.valueOf(((Number) it.next()).intValue() / 255.0d));
                }
                c0s1p.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject.put("textColor", new JSONArray((Collection) arrayList)));
            }
        };
    }
}
