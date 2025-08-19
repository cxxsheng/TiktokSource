package X;

import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.group.impl.business.album.cardrequest.SharedAlbumMediaCardRequestHandler;
import com.ss.android.ugc.aweme.im.group.impl.business.album.cardrequest.SharedAlbumSireCell;
import com.ss.android.ugc.aweme.im.group.impl.business.album.ui.SharedAlbumMorePopover;
import com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumDataController;

/* renamed from: X.0McN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public interface InterfaceC576400McN {
    void LIZ(long j, String str, boolean z);

    SharedAlbumSireCell LIZIZ(int i, ViewGroup viewGroup);

    SharedAlbumMediaCardRequestHandler LIZJ();

    SharedAlbumDataController LIZLLL();

    void LJ(Aweme aweme);

    boolean LJFF();

    String LJI(Integer num, String str);

    boolean LJII(Integer num, Integer num2);

    SharedAlbumMorePopover LJIIIIZZ();

    void permission();
}
