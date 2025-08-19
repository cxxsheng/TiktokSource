package com.bytedance.android.live.revenue.platform.network.api;

import X.AbstractC21067417Pp;
import X.InterfaceC1610706Cg;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes39.dex */
public interface INetworkService extends InterfaceC1610706Cg {
    void LJIJJ(Biz biz, AbstractC21067417Pp abstractC21067417Pp);

    <DATA, EXTRA extends Extra> Observable<ExtraResponse<DATA, EXTRA>> LJJIZ(Biz biz, String str, Type type, Type type2, List<? extends AbstractC21067417Pp> list, Map<String, String> map, Map<String, String> map2, Map<String, ? extends List<String>> map3);

    void LJJJ(Biz biz, AbstractC21067417Pp abstractC21067417Pp);

    <DATA, EXTRA extends Extra> Observable<ExtraResponse<DATA, EXTRA>> o1(Biz biz, String str, Type type, Type type2, List<? extends AbstractC21067417Pp> list, Map<String, String> map, Map<String, String> map2, Map<String, ? extends List<String>> map3, Map<String, String> map4, Map<String, ? extends List<String>> map5, JsonObject jsonObject);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes27.dex */
    public static final class Biz {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Biz[] $VALUES;
        public static final Biz GameCp;
        public static final Biz MultiLink;
        public static final Biz Revenue;

        public static EnumEntries<Biz> getEntries() {
            return $ENTRIES;
        }

        public static Biz[] values() {
            return (Biz[]) $VALUES.clone();
        }

        static {
            Biz biz = new Biz("Revenue", 0);
            Revenue = biz;
            Biz biz2 = new Biz("MultiLink", 1);
            MultiLink = biz2;
            Biz biz3 = new Biz("GameCp", 2);
            GameCp = biz3;
            Biz[] bizArr = {biz, biz2, biz3};
            $VALUES = bizArr;
            $ENTRIES = EnumEntriesKt.enumEntries(bizArr);
        }

        public static Biz valueOf(String str) {
            return (Biz) Enum.valueOf(Biz.class, str);
        }

        public Biz(String str, int i) {
        }
    }
}
