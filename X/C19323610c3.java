package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

@Deprecated(message = "不要直接拿 Builder 构建", replaceWith = @ReplaceWith(expression = "RelationUsernameConfig.build()", imports = {""}))
/* renamed from: X.10c3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19323610c3 {
    public boolean LIZJ;
    public int LIZ = -1;
    public boolean LIZIZ = true;
    public Map<String, Boolean> LIZLLL = new LinkedHashMap();

    public final C19323910c6 LIZ() {
        return new C19323910c6(this);
    }
}
