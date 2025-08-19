package Y;

import X.AbstractC21647719h2;
import X.C0R2S;
import X.C0R2W;
import X.C0R84;
import X.C679140Qdh;
import X.C679150Qdi;
import android.util.Pair;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.story.next.QuickShootRecordNextAction;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class AObjectS73S0200000_16 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS73S0200000_16 aObjectS73S0200000_16, Object obj) {
        String id;
        Effect effect;
        C0R2S c0r2s = (C0R2S) obj;
        if (c0r2s != null) {
            C0R2S c0r2s2 = (C0R2S) aObjectS73S0200000_16.l0;
            String id2 = null;
            if (c0r2s2 != null && (effect = c0r2s2.LIZIZ) != null) {
                id = effect.getId();
            } else {
                id = null;
            }
            Effect effect2 = c0r2s.LIZIZ;
            if (effect2 != null) {
                id2 = effect2.getId();
            }
            if (!Intrinsics.areEqual(id, id2)) {
                ((C0R2W) aObjectS73S0200000_16.l1).c.setVisibility(8);
            } else {
                ((C0R2W) aObjectS73S0200000_16.l1).c.setVisibility(0);
            }
        }
    }

    public static final void onChanged$2(AObjectS73S0200000_16 aObjectS73S0200000_16, Object obj) {
        Integer num = (Integer) obj;
        AbstractC21647719h2 abstractC21647719h2 = (AbstractC21647719h2) aObjectS73S0200000_16.l0;
        Intrinsics.checkNotNull(num);
        if (Intrinsics.areEqual(abstractC21647719h2.getPagerNameByIndex(num.intValue()), "page_record")) {
            QuickShootRecordNextAction quickShootRecordNextAction = (QuickShootRecordNextAction) aObjectS73S0200000_16.l1;
            C0R84 c0r84LJIIIIZZ = quickShootRecordNextAction.LJIIIIZZ();
            Intrinsics.checkNotNullParameter(c0r84LJIIIIZZ, "<set-?>");
            quickShootRecordNextAction.f12873m = c0r84LJIIIIZZ;
        }
    }

    public static final void onChanged$1(AObjectS73S0200000_16 aObjectS73S0200000_16, Object obj) {
        Pair pair = (Pair) obj;
        if (pair != null) {
            Integer num = (Integer) pair.first;
            String str = (String) pair.second;
            if (num != null) {
                if (num.intValue() == 7) {
                    C679150Qdi c679150Qdi = (C679150Qdi) aObjectS73S0200000_16.l0;
                    Intrinsics.checkNotNull(str);
                    c679150Qdi.LIZ.LJIJJ(str);
                } else if (num.intValue() == 16) {
                    Disposable disposable = ((C679150Qdi) aObjectS73S0200000_16.l0).LJFF;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    ((C679150Qdi) aObjectS73S0200000_16.l0).LJFF = Observable.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS489S0200000_16((AppCompatActivity) aObjectS73S0200000_16.l1, (C679150Qdi) aObjectS73S0200000_16.l0, 302), 60));
                } else if (num.intValue() == 9) {
                    ((C679150Qdi) aObjectS73S0200000_16.l0).LIZ(true, false);
                }
            }
            C679140Qdh c679140Qdh = ((C679150Qdi) aObjectS73S0200000_16.l0).LIZIZ;
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            TextView textView = null;
            if (iIntValue != 2) {
                if (iIntValue != 3) {
                    if (iIntValue != 5) {
                        if (iIntValue != 7) {
                            if (iIntValue != 16) {
                                c679140Qdh.getClass();
                                return;
                            }
                            TextView textView2 = c679140Qdh.LIZJ;
                            if (textView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("hintTextView");
                            } else {
                                textView = textView2;
                            }
                            textView.setText(R.string.__res_0x7f11214b);
                            return;
                        }
                        TextView textView3 = c679140Qdh.LIZJ;
                        if (textView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("hintTextView");
                        } else {
                            textView = textView3;
                        }
                        textView.setText(R.string.__res_0x7f111ffd);
                        return;
                    }
                    TextView textView4 = c679140Qdh.LIZJ;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("hintTextView");
                    } else {
                        textView = textView4;
                    }
                    textView.setText(R.string.__res_0x7f11215d);
                    return;
                }
                TextView textView5 = c679140Qdh.LIZJ;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hintTextView");
                } else {
                    textView = textView5;
                }
                textView.setText(R.string.__res_0x7f1121c5);
                return;
            }
            TextView textView6 = c679140Qdh.LIZJ;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hintTextView");
            } else {
                textView = textView6;
            }
            textView.setText(R.string.__res_0x7f111fdd);
        }
    }

    public AObjectS73S0200000_16(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
