package X;

import com.bytedance.android.ec.core.apt.ActionType;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DdE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC347610DdE extends AbstractC347600DdD {
    public final String LIZJ;

    @SerializedName("name")
    public final String LIZLLL;

    public Unit LIZLLL(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        return null;
    }

    @Override // X.AbstractC347600DdD
    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public AbstractC347610DdE() {
        this("");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC347610DdE(String path) {
        String strName;
        super(ActionType.NetWork);
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZJ = path;
        StringBuilder sb = StringBuilderCache.get();
        ActionType actionTypeLIZJ = LIZJ();
        if (actionTypeLIZJ != null) {
            strName = actionTypeLIZJ.name();
        } else {
            strName = null;
        }
        sb.append(strName);
        sb.append('/');
        sb.append(path);
        this.LIZLLL = StringBuilderCache.release(sb);
    }
}
