package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.172e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC210065172e extends InterfaceC21248317yo<InterfaceC210065172e> {
    public static final C17TG LJJIIJZLJL = C17TG.LIZ;

    List<String> getTags();

    int getType();
}
