package X;

import Y.AConsumerS134S0100000_47;
import android.view.View;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;
import com.dragon.reader.lib.drawlevel.view.AbsReaderLayout;

/* renamed from: X.1Bik, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2216791Bik implements OnApplyWindowInsetsListener {
    public final /* synthetic */ AbsReaderLayout a;

    public C2216791Bik(AbsReaderLayout absReaderLayout) {
        this.a = absReaderLayout;
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        this.a.getConcaveHeight().subscribe(new AConsumerS134S0100000_47(this, 17));
        return windowInsetsCompat;
    }
}
