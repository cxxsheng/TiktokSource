package X;

import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.PlayMode;

/* renamed from: X.1Asx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public interface InterfaceC2197641Asx {
    PlaybackState LIZ();

    void LIZLLL(C2194581Ao1 c2194581Ao1, C18RH c18rh);

    boolean LJI(int i);

    void LJII(InterfaceC2199061AvF interfaceC2199061AvF);

    void LJIIIZ(C2194581Ao1 c2194581Ao1, C18RH c18rh);

    InterfaceC2195061Aon LJIILIIL();

    void LJIJ(InterfaceC2199061AvF interfaceC2199061AvF);

    void LJJI(PlayMode playMode, boolean z);

    PageContext LJJIIJ();

    void addMusicQueueListener(IMusicQueueListener iMusicQueueListener);

    C2194581Ao1 getCurrent();

    C2194581Ao1 getNext();

    PlayMode getPlayMode();

    void pause(C18RH c18rh);

    void play(C18RH c18rh);

    void removeMusicQueueListener(IMusicQueueListener iMusicQueueListener);

    void stop(C18RH c18rh);
}
