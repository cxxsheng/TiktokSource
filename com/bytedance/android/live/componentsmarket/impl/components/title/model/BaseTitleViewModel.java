package com.bytedance.android.live.componentsmarket.impl.components.title.model;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSTitleIcon;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes34.dex */
public abstract class BaseTitleViewModel extends ViewModel {
    public static final /* synthetic */ int g = 0;
    public final NextLiveData<String> a = new NextLiveData<>();
    public final NextLiveData<String> b = new NextLiveData<>();
    public final NextLiveData<Boolean> c = new NextLiveData<>();
    public final NextLiveData<Boolean> d = new NextLiveData<>();
    public final NextLiveData<Boolean> e = new NextLiveData<>();
    public final NextLiveData<VSTitleIcon> f = new NextLiveData<>();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ComponentsType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ComponentsType[] $VALUES;
        public static final ComponentsType IS_MEDIA;
        public static final ComponentsType IS_VS;

        public static EnumEntries<ComponentsType> getEntries() {
            return $ENTRIES;
        }

        public static ComponentsType[] values() {
            return (ComponentsType[]) $VALUES.clone();
        }

        static {
            ComponentsType componentsType = new ComponentsType("IS_MEDIA", 0);
            IS_MEDIA = componentsType;
            ComponentsType componentsType2 = new ComponentsType("IS_VS", 1);
            IS_VS = componentsType2;
            ComponentsType[] componentsTypeArr = {componentsType, componentsType2};
            $VALUES = componentsTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(componentsTypeArr);
        }

        public static ComponentsType valueOf(String str) {
            return (ComponentsType) Enum.valueOf(ComponentsType.class, str);
        }

        public ComponentsType(String str, int i) {
        }
    }
}
