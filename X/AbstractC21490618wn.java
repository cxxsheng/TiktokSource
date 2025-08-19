package X;

import android.content.Context;
import com.ss.android.mannor_data.model.AdData;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18wn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21490618wn {
    public Function1<? super C21490718wo, Boolean> action;
    public C21390618gf clickMobParams;
    public final List<String> matchedUriHost = new ArrayList();
    public String name;
    public int priority;

    public abstract boolean meetCondition(AdData adData, Context context);

    public abstract boolean realHandle(C21490718wo c21490718wo, Context context);

    public final Function1<C21490718wo, Boolean> getAction() {
        return this.action;
    }

    public final C21390618gf getClickMobParams() {
        return this.clickMobParams;
    }

    public List<String> getMatchedUriHost() {
        return this.matchedUriHost;
    }

    public final String getName() {
        return this.name;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final void setAction(Function1<? super C21490718wo, Boolean> function1) {
        this.action = function1;
    }

    public final void setClickMobParams(C21390618gf c21390618gf) {
        this.clickMobParams = c21390618gf;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPriority(int i) {
        this.priority = i;
    }

    public final void parseClickMobParams(C21490718wo clickDataModel) {
        Intrinsics.checkNotNullParameter(clickDataModel, "clickDataModel");
        this.clickMobParams = new C21390618gf(clickDataModel.LJ.optString("tag"), clickDataModel.LJ.optString("refer"), clickDataModel.LJ.optJSONObject(MiPushMessage.KEY_EXTRA), clickDataModel.LJ.optJSONObject("adExtraData"));
    }

    public final boolean handle(C21490718wo clickDataModel, Context context) {
        Intrinsics.checkNotNullParameter(clickDataModel, "clickDataModel");
        parseClickMobParams(clickDataModel);
        return realHandle(clickDataModel, context);
    }
}
