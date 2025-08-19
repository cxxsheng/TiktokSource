package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.171l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC210046171l extends InterfaceC21248317yo<InterfaceC210046171l> {
    public static final C17TH LJJIJ = C17TH.LIZ;

    String getData();

    String getFrom();

    List<String> getTo();
}
