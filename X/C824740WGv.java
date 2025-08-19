package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.filter.custom_view.PadChannelFilterLayout;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0WGv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C824740WGv implements Iterable<View>, KMappedMarker {
    public final /* synthetic */ ViewGroup a;

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        return new C824750WGw(this.a);
    }

    public C824740WGv(PadChannelFilterLayout padChannelFilterLayout) {
        this.a = padChannelFilterLayout;
    }
}
