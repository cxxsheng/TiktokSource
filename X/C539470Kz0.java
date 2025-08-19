package X;

import android.view.View;
import android.view.ViewStub;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VisualSpeechParagraph;
import io.reactivex.functions.Consumer;
import java.util.List;

/* renamed from: X.0Kz0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C539470Kz0<T> implements Consumer {
    public final /* synthetic */ C539480Kz1 a;
    public final /* synthetic */ boolean b;

    public C539470Kz0(C539480Kz1 c539480Kz1, boolean z) {
        this.a = c539480Kz1;
        this.b = z;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        boolean z;
        String eventType;
        String str;
        String eventType2;
        String str2;
        String eventType3;
        String str3;
        MutableLiveData<Boolean> mutableLiveData;
        C532140KnB c532140KnB = (C532140KnB) obj;
        this.a.vV(false);
        List<VisualSpeechParagraph> listLIZ = c532140KnB.LIZ();
        if (listLIZ != null && !listLIZ.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        String str4 = "";
        if (!z) {
            if (this.b) {
                this.a.uV(false);
            }
            C19VF c19vf = this.a.d;
            if (c19vf != null && (mutableLiveData = c19vf.f) != null) {
                mutableLiveData.setValue(Boolean.TRUE);
            }
            C19VI c19vi = this.a.c;
            if (c19vi == null || (eventType3 = c19vi.getEventType()) == null) {
                eventType3 = "";
            }
            C19VI c19vi2 = this.a.c;
            if (c19vi2 != null && (str3 = c19vi2.f) != null) {
                str4 = str3;
            }
            C1093120eRX.LJ(eventType3, str4, null, true);
        } else if (c532140KnB.LIZJ()) {
            View view = this.a.getView();
            if (view != null) {
                C1077180e1p.LIZJ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._47f_res_0x7f0ac9f2));
            }
            C19VI c19vi3 = this.a.c;
            if (c19vi3 == null || (eventType2 = c19vi3.getEventType()) == null) {
                eventType2 = "";
            }
            C19VI c19vi4 = this.a.c;
            if (c19vi4 != null && (str2 = c19vi4.f) != null) {
                str4 = str2;
            }
            C1093120eRX.LJ(eventType2, str4, c532140KnB.LIZLLL, false);
        } else {
            this.a.uV(true);
            C19VI c19vi5 = this.a.c;
            if (c19vi5 == null || (eventType = c19vi5.getEventType()) == null) {
                eventType = "";
            }
            C19VI c19vi6 = this.a.c;
            if (c19vi6 != null && (str = c19vi6.f) != null) {
                str4 = str;
            }
            C1093120eRX.LJ(eventType, str4, c532140KnB.LIZLLL, false);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryParagraphs, retry: ");
        sb.append(this.b);
        sb.append(", data: ");
        sb.append(listLIZ);
        C19VL.LIZIZ("VisualSpeechTextFragment", StringBuilderCache.release(sb), false);
    }
}
