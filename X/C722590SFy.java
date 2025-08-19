package X;

import android.text.TextUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.ugc.aweme.social.SocialData;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SFy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C722590SFy implements InterfaceC738290Squ, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] c;
    public final ObjectContainer a;
    public final C680150QfK b;

    @Override // X.InterfaceC738290Squ
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC738290Squ
    public final boolean LIZ() {
        Intrinsics.checkNotNullParameter(LJIIIZ(), "<this>");
        return true;
    }

    @Override // X.InterfaceC738290Squ
    public final boolean LIZLLL() {
        return CreationReviewerExtKt.LLLLLLL(LJIIIZ());
    }

    @Override // X.InterfaceC738290Squ
    public final boolean LJ() {
        Intrinsics.checkNotNullParameter(LJIIIZ(), "<this>");
        return true;
    }

    public final CreationData LJIIIZ() {
        return (CreationData) this.b.getValue(this, c[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C722590SFy.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        c = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC738290Squ
    public final int Bi() {
        return LJIIIZ().getEditorData().getAudioData().getMusicStartTime();
    }

    @Override // X.InterfaceC738290Squ
    public final boolean LJFF() {
        StickerInfo stickerInfo = LJIIIZ().getStickerInfo();
        if (stickerInfo != null) {
            return stickerInfo.isMusicBeatSticker();
        }
        return false;
    }

    @Override // X.InterfaceC738290Squ
    public final boolean LJI() {
        CreationData creationDataLJIIIZ = LJIIIZ();
        Intrinsics.checkNotNullParameter(creationDataLJIIIZ, "<this>");
        if (!creationDataLJIIIZ.getEditContextModel().isPhotoMvMode() && CreationReviewerExtKt.LLLLLLLLLL(creationDataLJIIIZ)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC738290Squ
    public final boolean LJIIIIZZ() {
        return CreationReviewerExtKt.LLJZIJLIL(LJIIIZ(), LJIIIZ().getEditorData().getAudioData().getMusic());
    }

    @Override // X.InterfaceC738290Squ
    public final EditMusicModel LJJIFFI() {
        return LJIIIZ().getEditorData().getAudioData().getMusicModel();
    }

    @Override // X.InterfaceC738290Squ
    public final String getMusicId() {
        return LJIIIZ().getEditorData().getAudioData().getMusicId();
    }

    @Override // X.InterfaceC738290Squ
    public final int LJIIL() {
        return LJIIIZ().getEditorData().getAudioData().getMusicStartTime() + LJIIIZ().getEditorData().getAudioData().getMusicDuration();
    }

    @Override // X.InterfaceC738290Squ
    public final boolean LJII() {
        String deliveredMusicId;
        CreationData creationDataLJIIIZ = LJIIIZ();
        Intrinsics.checkNotNullParameter(creationDataLJIIIZ, "<this>");
        boolean z = false;
        if (CreationReviewerExtKt.LJIJI(creationDataLJIIIZ) || C703480Rbr.LIZ() || creationDataLJIIIZ.getEditorData().getAudioData().getMusic() != null || creationDataLJIIIZ.fromDraft()) {
            return false;
        }
        C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
        if (c1aohLJLJLLL.LJJJLL() || c1aohLJLJLLL.LJIL()) {
            return false;
        }
        SocialData socialData = creationDataLJIIIZ.getSocialData();
        if (socialData != null) {
            deliveredMusicId = socialData.getDeliveredMusicId();
        } else {
            deliveredMusicId = null;
        }
        if (!TextUtils.isEmpty(deliveredMusicId)) {
            return false;
        }
        if ((creationDataLJIIIZ.getEditorData().getPackData().size() == 1 && TextUtils.equals(CreationReviewerExtKt.LJJIJLIJ(creationDataLJIIIZ), "upload")) || (CreationReviewerExtKt.LLZZZIL(creationDataLJIIIZ) && CreationReviewerExtKt.LJI(creationDataLJIIIZ))) {
            return true;
        }
        String autoLoadMusicId = creationDataLJIIIZ.getEditorData().getAudioData().getAutoLoadMusicId();
        if (autoLoadMusicId == null || autoLoadMusicId.length() == 0) {
            z = true;
        }
        return !z;
    }

    public C722590SFy(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
    }

    @Override // X.InterfaceC738290Squ
    public final int LIZIZ(int i) {
        if (i > LJIIIZ().getEditorData().getAudioData().getMusicDuration() + 1000) {
            Intrinsics.checkNotNullParameter(LJIIIZ(), "<this>");
            return 1;
        }
        return 0;
    }
}
