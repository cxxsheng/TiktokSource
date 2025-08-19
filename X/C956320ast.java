package X;

import com.bytedance.android.livesdkapi.depend.model.live.DslTypeInt;
import com.bytedance.android.livesdkapi.depend.model.live.LiveDSLModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ast, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C956320ast {
    public static C956230ask LIZIZ(LiveDSLModel model) {
        String str;
        String hashCode;
        String strValueOf;
        Intrinsics.checkNotNullParameter(model, "model");
        long dslType = model.getDslType();
        if (dslType == DslTypeInt.DslTypeSlice.getValue()) {
            str = "Slice";
        } else if (dslType == DslTypeInt.DslTypeLynxAir.getValue()) {
            str = "LynxAir";
        } else if (dslType == DslTypeInt.DslTypeLynx.getValue()) {
            str = "Lynx";
        } else {
            str = "Unknown";
        }
        Intrinsics.areEqual(str, "Lynx");
        String url = model.getUrl();
        if ((url != null && url.length() > 0) || model.getHashCode() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            String url2 = model.getUrl();
            if (url2 == null || (strValueOf = Integer.valueOf(url2.hashCode()).toString()) == null) {
                strValueOf = String.valueOf(model.getId());
            }
            sb.append(strValueOf);
            sb.append('-');
            sb.append(model.getHashCode());
            hashCode = StringBuilderCache.release(sb);
        } else {
            hashCode = "";
        }
        String id = String.valueOf(model.getId());
        String sliceContent = model.getSliceContent();
        String url3 = model.getUrl();
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(hashCode, "hashCode");
        C956230ask c956230ask = new C956230ask(new C2323751Fqs(id, hashCode), new C956330asu(sliceContent, url3), str);
        LiveDSLModel.ExtraInfo extra = model.getExtra();
        if (extra != null) {
            C956310ass c956310ass = new C956310ass();
            c956310ass.LIZIZ = extra.getWidth();
            c956310ass.LIZ = extra.getHeight();
            c956230ask.LIZLLL = c956310ass;
        }
        return c956230ask;
    }

    public static C956230ask LIZ(String id, String hashCode, String content) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(hashCode, "hashCode");
        Intrinsics.checkNotNullParameter(content, "content");
        return new C956230ask(new C2323751Fqs(id, hashCode), new C956330asu(content, null, 2), "Slice");
    }
}
