package X;

import Y.ACallableS406S0100000_19;
import Y.AConsumerS138S0100000_51;
import android.text.TextUtils;
import androidx.room.Room;
import com.bytedance.android.livesdk.i18n.db.I18nDatabase;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;

/* renamed from: X.1HPc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2361411HPc {
    public static C0UZP LJIIIIZZ;
    public static InterfaceC773680UGl LJIIIZ;
    public final String LIZ;
    public InterfaceC2361431HPe LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public long LJ;
    public Map<String, String> LJFF;
    public Disposable LJI;
    public Disposable LJII;

    public final void LIZ() {
        if (this.LIZJ) {
            return;
        }
        this.LIZJ = true;
        this.LJI = Flowable.LJIJ(new ACallableS406S0100000_19(this, 2)).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS138S0100000_51(this, 6), new AConsumerS138S0100000_51(this, 7));
    }

    public C2361411HPc(String str, C2361421HPd c2361421HPd) {
        this.LIZ = str;
        this.LIZIZ = c2361421HPd;
        if (LJIIIIZZ == null) {
            I18nDatabase i18nDatabase = (I18nDatabase) Room.databaseBuilder(C1621630sBy.LJI().getApplicationContext(), I18nDatabase.class, "i18n_live").build();
            LJIIIIZZ = i18nDatabase.LIZLLL();
            LJIIIZ = i18nDatabase.LIZJ();
        }
    }

    public final void LIZIZ(final long j, final Map<String, String> map) {
        if (!TextUtils.isEmpty(this.LIZ) && map != null && !map.isEmpty()) {
            if (this.LIZLLL) {
                this.LJ = j;
                this.LJFF = map;
                return;
            } else {
                this.LIZLLL = true;
                this.LJII = Flowable.LJIJ(new Callable() { // from class: X.0UZO
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        C2361411HPc c2361411HPc = this.a;
                        Map map2 = map;
                        long j2 = j;
                        c2361411HPc.getClass();
                        Set<Map.Entry> setEntrySet = map2.entrySet();
                        ArrayList arrayList = new ArrayList();
                        for (Map.Entry entry : setEntrySet) {
                            if (!TextUtils.isEmpty((CharSequence) entry.getKey()) && !TextUtils.isEmpty((CharSequence) entry.getValue())) {
                                arrayList.add(new C0UZR((String) entry.getKey(), (String) entry.getValue()));
                            }
                        }
                        C2361411HPc.LJIIIIZZ.empty();
                        C2361411HPc.LJIIIIZZ.insert(arrayList);
                        C2361411HPc.LJIIIZ.LIZ(new C0UZS("locale", c2361411HPc.LIZ));
                        C2361411HPc.LJIIIZ.LIZ(new C0UZS("version", String.valueOf(j2)));
                        return Boolean.TRUE;
                    }
                }).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS138S0100000_51(this, 8), new AConsumerS138S0100000_51(this, 9));
                return;
            }
        }
        TextUtils.isEmpty(this.LIZ);
    }
}
