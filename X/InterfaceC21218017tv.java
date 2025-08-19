package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.17tv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21218017tv extends InterfaceC21248317yo<InterfaceC21218017tv> {
    public static final C21217817tt LLJLLL = C21217817tt.LIZ;

    List<Integer> getEnableDefaultSelectLockedCardTabs();

    List<Integer> getEnableManualSelectLockedCardTabs();

    boolean getEnableShowIconForLastSendCard();
}
