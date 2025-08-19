package X;

import com.bytedance.android.livesdkapi.model.ModeType;
import com.bytedance.android.livesdkapi.model.TabName;
import com.bytedance.android.livesdkapi.model.UserType;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0Pfk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C654930Pfk {

    @SerializedName("live_ktv_first_level_tab_config")
    public final List<C654810PfY> LIZ;

    public final List<C654810PfY> LIZ() {
        return this.LIZ;
    }

    public C654930Pfk() {
        ArrayList arrayList = new ArrayList();
        this.LIZ = arrayList;
        arrayList.clear();
        C654810PfY c654810PfY = new C654810PfY(ModeType.KTV_MODE.getValue(), new ArrayList());
        List<C654940Pfl> listLIZ = c654810PfY.LIZ();
        TabName tabName = TabName.ORDERED_SONG;
        String value = tabName.getValue();
        UserType userType = UserType.ALL;
        listLIZ.add(new C654940Pfl(value, userType.getValue(), false));
        List<C654940Pfl> listLIZ2 = c654810PfY.LIZ();
        TabName tabName2 = TabName.ORDER_SONG;
        listLIZ2.add(new C654940Pfl(tabName2.getValue(), userType.getValue(), true));
        List<C654940Pfl> listLIZ3 = c654810PfY.LIZ();
        TabName tabName3 = TabName.MY_SONG;
        listLIZ3.add(new C654940Pfl(tabName3.getValue(), userType.getValue(), true));
        arrayList.add(c654810PfY);
        C654810PfY c654810PfY2 = new C654810PfY(ModeType.SOLO_KTV.getValue(), new ArrayList());
        c654810PfY2.LIZ().add(new C654940Pfl(tabName2.getValue(), userType.getValue(), true));
        c654810PfY2.LIZ().add(new C654940Pfl(tabName3.getValue(), userType.getValue(), true));
        arrayList.add(c654810PfY2);
        C654810PfY c654810PfY3 = new C654810PfY(ModeType.KTV_COMPONENT.getValue(), new ArrayList());
        c654810PfY3.LIZ().add(new C654940Pfl(tabName.getValue(), userType.getValue(), false));
        c654810PfY3.LIZ().add(new C654940Pfl(TabName.WANT_LISTEN.getValue(), UserType.AUDIENCE.getValue(), false));
        c654810PfY3.LIZ().add(new C654940Pfl(tabName2.getValue(), userType.getValue(), true));
        c654810PfY3.LIZ().add(new C654940Pfl(TabName.AUDIENCE_SING.getValue(), UserType.ANCHOR.getValue(), false));
        c654810PfY3.LIZ().add(new C654940Pfl(tabName3.getValue(), userType.getValue(), true));
        arrayList.add(c654810PfY3);
        C654810PfY c654810PfY4 = new C654810PfY(ModeType.VIDEO_CHORUS.getValue(), new ArrayList());
        c654810PfY4.LIZ().add(new C654940Pfl(tabName.getValue(), userType.getValue(), false));
        c654810PfY4.LIZ().add(new C654940Pfl(tabName2.getValue(), userType.getValue(), true));
        c654810PfY4.LIZ().add(new C654940Pfl(tabName3.getValue(), userType.getValue(), true));
        arrayList.add(c654810PfY4);
        C654810PfY c654810PfY5 = new C654810PfY(ModeType.MUSIC_EFFECT.getValue(), new ArrayList());
        c654810PfY5.LIZ().add(new C654940Pfl(TabName.EFFECT_MUSIC.getValue(), userType.getValue(), false));
        arrayList.add(c654810PfY5);
    }
}
