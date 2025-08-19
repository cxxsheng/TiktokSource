package X;

import Y.ACListenerS7S0101000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.tools.infini.music.soundeffect.SoundEffectPlayHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DUS, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DUS extends AbstractC2258921DMx<MusicBuzModel> {
    public final SoundEffectPlayHelper k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public C1DUY f4700m;
    public RecyclerView n;
    public C20553615Nz o;
    public String p;
    public final C1DUU q;
    public final C1DUT r;
    public MusicBuzModel s;

    public final void LLLLLILLIL() {
        C20553615Nz c20553615Nz = this.o;
        if (c20553615Nz.LIZ == -1) {
            return;
        }
        if (c20553615Nz.LIZJ || c20553615Nz.LIZLLL) {
            LLLLLJIL(C20553615Nz.LIZ(c20553615Nz, false, false));
        }
    }

    public final void LLLLLL() {
        C20553515Ny c20553515Ny;
        int i = this.o.LIZ;
        SoundEffectPlayHelper soundEffectPlayHelper = this.k;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
        if (soundEffectPlayHelper.LIZ.LIZJ()) {
            soundEffectPlayHelper.LIZ.LJII();
            MusicBuzModel musicBuzModel = soundEffectPlayHelper.LIZIZ;
            if (musicBuzModel != null) {
                ((C1DSE) soundEffectPlayHelper.LIZJ.getValue()).LIZIZ(musicBuzModel);
            }
            soundEffectPlayHelper.LIZIZ = null;
        }
        soundEffectPlayHelper.LIZ.e = false;
        this.o.getClass();
        C20553615Nz c20553615Nz = new C20553615Nz(i, false, false, false);
        RecyclerView recyclerView = this.n;
        if (recyclerView != null) {
            viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(c20553615Nz.LIZ);
        }
        if ((viewHolderFindViewHolderForAdapterPosition instanceof C20553515Ny) && (c20553515Ny = (C20553515Ny) viewHolderFindViewHolderForAdapterPosition) != null) {
            c20553515Ny.h2(c20553615Nz);
        }
        this.o.LIZ = -1;
        this.p = "";
    }

    public final void LLLLLJIL(C20553615Nz c20553615Nz) {
        C20553515Ny c20553515Ny;
        this.o = c20553615Nz;
        int i = c20553615Nz.LIZ;
        if (i != -1) {
            RecyclerView recyclerView = this.n;
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
            if (recyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
            }
            if ((viewHolderFindViewHolderForAdapterPosition instanceof C20553515Ny) && (c20553515Ny = (C20553515Ny) viewHolderFindViewHolderForAdapterPosition) != null) {
                c20553515Ny.h2(c20553615Nz);
            }
        }
    }

    public final List<MusicBuzModel> LLLLLJLJLL(List<MusicBuzModel> list) {
        String mid;
        Music music;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String mid2 = ((MusicBuzModel) obj).getMusic().getMid();
            MusicBuzModel musicBuzModel = this.s;
            if (musicBuzModel != null && (music = musicBuzModel.getMusic()) != null) {
                mid = music.getMid();
            } else {
                mid = null;
            }
            if (!Intrinsics.areEqual(mid2, mid)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // X.AbstractC2258921DMx
    public final void setData(List<MusicBuzModel> list) {
        ArrayList arrayList;
        if (this.s == null) {
            super.setData(list);
            return;
        }
        List<MusicBuzModel> listLLLLLJLJLL = null;
        if (list != null) {
            listLLLLLJLJLL = LLLLLJLJLL(list);
        }
        if ((listLLLLLJLJLL instanceof ArrayList) && (arrayList = (ArrayList) listLLLLLJLJLL) != null) {
            MusicBuzModel musicBuzModel = this.s;
            Intrinsics.checkNotNull(musicBuzModel);
            arrayList.add(0, musicBuzModel);
        }
        super.setData(listLLLLLJLJLL);
    }

    @Override // X.C1D2B
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2101, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C20553515Ny(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.1DUT] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.1DUU, java.lang.Object] */
    public C1DUS(SoundEffectPlayHelper musicPlayHelper, String categoryId) {
        Intrinsics.checkNotNullParameter(musicPlayHelper, "musicPlayHelper");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        this.k = musicPlayHelper;
        this.l = categoryId;
        this.o = new C20553615Nz(true, 13);
        this.p = "";
        ?? r1 = new C1DSE() { // from class: X.1DUU
            @Override // X.C1DSE
            public final void LIZLLL(MusicBuzModel musicBuzModel) {
                Intrinsics.checkNotNullParameter(musicBuzModel, "musicBuzModel");
                if (!Intrinsics.areEqual(musicBuzModel.getCategoryID(), this.LIZ.l) && !Intrinsics.areEqual(musicBuzModel.getMusic().getMid(), this.LIZ.p)) {
                    this.LIZ.LLLLLILLIL();
                    return;
                }
                C1DUY c1duy = this.LIZ.f4700m;
                if (c1duy != null) {
                    c1duy.LIZIZ(musicBuzModel);
                }
            }

            @Override // X.C1DSE
            public final void LIZIZ(MusicBuzModel musicBuzModel) {
                Intrinsics.checkNotNullParameter(musicBuzModel, "musicBuzModel");
                if (!Intrinsics.areEqual(musicBuzModel.getCategoryID(), this.LIZ.l) && !Intrinsics.areEqual(musicBuzModel.getMusic().getMid(), this.LIZ.p)) {
                    this.LIZ.LLLLLILLIL();
                    return;
                }
                C1DUS c1dus = this.LIZ;
                c1dus.LLLLLJIL(C20553615Nz.LIZ(c1dus.o, false, false));
                C1DUY c1duy = this.LIZ.f4700m;
                if (c1duy != null) {
                    c1duy.LIZIZ(musicBuzModel);
                }
            }

            @Override // X.C1DSE
            public final void LIZJ(MusicBuzModel musicBuzModel) {
                Intrinsics.checkNotNullParameter(musicBuzModel, "musicBuzModel");
                if (!Intrinsics.areEqual(musicBuzModel.getCategoryID(), this.LIZ.l) && !Intrinsics.areEqual(musicBuzModel.getMusic().getMid(), this.LIZ.p)) {
                    this.LIZ.LLLLLILLIL();
                    return;
                }
                C1DUS c1dus = this.LIZ;
                c1dus.LLLLLJIL(C20553615Nz.LIZ(c1dus.o, false, true));
                C1DUY c1duy = this.LIZ.f4700m;
                if (c1duy != null) {
                    c1duy.LIZLLL(musicBuzModel);
                }
            }

            @Override // X.C1DSE
            public final void LJ(MusicBuzModel musicBuzModel) {
                Intrinsics.checkNotNullParameter(musicBuzModel, "musicBuzModel");
                if (!Intrinsics.areEqual(musicBuzModel.getCategoryID(), this.LIZ.l) && !Intrinsics.areEqual(musicBuzModel.getMusic().getMid(), this.LIZ.p)) {
                    this.LIZ.LLLLLILLIL();
                    return;
                }
                C1DUS c1dus = this.LIZ;
                c1dus.LLLLLJIL(C20553615Nz.LIZ(c1dus.o, true, false));
                C1DUY c1duy = this.LIZ.f4700m;
                if (c1duy != null) {
                    c1duy.LJ(musicBuzModel);
                }
            }

            @Override // X.C1DSE
            public final void LIZ(MusicBuzModel musicBuzModel, boolean z, String msg) {
                Intrinsics.checkNotNullParameter(musicBuzModel, "musicBuzModel");
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (!Intrinsics.areEqual(musicBuzModel.getCategoryID(), this.LIZ.l) && !Intrinsics.areEqual(musicBuzModel.getMusic().getMid(), this.LIZ.p)) {
                    this.LIZ.LLLLLILLIL();
                    return;
                }
                if (z) {
                    this.LIZ.LLLLLL();
                }
                C1DUY c1duy = this.LIZ.f4700m;
                if (c1duy != null) {
                    c1duy.LIZJ(musicBuzModel, z, msg);
                }
            }
        };
        this.q = r1;
        if (this.i == null) {
            this.i = new ArrayList();
        }
        musicPlayHelper.getClass();
        ((ArrayList) musicPlayHelper.LIZLLL).add(r1);
        this.r = new InterfaceC1255904p0() { // from class: X.1DUT
            @Override // X.InterfaceC1255904p0
            public final void LIZ(int i) {
                this.LIZ.LLLLLL();
                C1DUS c1dus = this.LIZ;
                C1DUY c1duy = c1dus.f4700m;
                if (c1duy != null) {
                    Object obj = c1dus.i.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    c1duy.LJFF((MusicBuzModel) obj);
                }
            }

            @Override // X.InterfaceC1255904p0
            public final void onItemClick(int i) {
                if (i >= 0 && i < this.LIZ.i.size()) {
                    C1DUS c1dus = this.LIZ;
                    C1DUY c1duy = c1dus.f4700m;
                    if (c1duy != null) {
                        Object obj = c1dus.i.get(i);
                        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                        c1duy.LIZ((MusicBuzModel) obj);
                    }
                    C1DUS c1dus2 = this.LIZ;
                    C20553615Nz c20553615Nz = c1dus2.o;
                    int i2 = c20553615Nz.LIZ;
                    if (i2 == i) {
                        if (c20553615Nz.LIZJ) {
                            SoundEffectPlayHelper soundEffectPlayHelper = c1dus2.k;
                            if (soundEffectPlayHelper.LIZ.LIZJ()) {
                                soundEffectPlayHelper.LIZ.LJII();
                                MusicBuzModel musicBuzModel = soundEffectPlayHelper.LIZIZ;
                                if (musicBuzModel != null) {
                                    ((C1DSE) soundEffectPlayHelper.LIZJ.getValue()).LIZIZ(musicBuzModel);
                                }
                                soundEffectPlayHelper.LIZIZ = null;
                            }
                            soundEffectPlayHelper.LIZ.e = false;
                            return;
                        }
                        SoundEffectPlayHelper soundEffectPlayHelper2 = c1dus2.k;
                        Object obj2 = c1dus2.i.get(i);
                        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                        soundEffectPlayHelper2.LIZIZ((MusicBuzModel) obj2);
                        return;
                    }
                    if (i2 != -1) {
                        c1dus2.LLLLLL();
                    }
                    c1dus2.o.LIZ = i;
                    String mid = ((MusicBuzModel) c1dus2.i.get(i)).getMusic().getMid();
                    if (mid == null) {
                        mid = "";
                    }
                    c1dus2.p = mid;
                    C1DUS c1dus3 = this.LIZ;
                    SoundEffectPlayHelper soundEffectPlayHelper3 = c1dus3.k;
                    Object obj3 = c1dus3.i.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
                    soundEffectPlayHelper3.LIZIZ((MusicBuzModel) obj3);
                }
            }
        };
    }

    @Override // X.C1D2B
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String strLIZ;
        if (viewHolder instanceof C20553515Ny) {
            C20553615Nz c20553615Nz = this.o;
            if (i != c20553615Nz.LIZ) {
                c20553615Nz = new C20553615Nz(i, false, false, false);
            }
            C20553515Ny c20553515Ny = (C20553515Ny) viewHolder;
            Object obj = this.i.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            MusicBuzModel model = (MusicBuzModel) obj;
            C1DUT onItemClickListener = this.r;
            c20553515Ny.getClass();
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
            c20553515Ny.d.setText(model.getMusic().getMusicName());
            TextView textView = c20553515Ny.e;
            int duration = model.getMusic().getDuration();
            if (duration < 1) {
                strLIZ = "00:01";
            } else {
                strLIZ = C534840KrX.LIZ(duration * 1000);
            }
            textView.setText(strLIZ);
            c20553515Ny.h2(c20553615Nz);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c20553515Ny.itemView, new ACListenerS7S0101000_2(i, onItemClickListener, 57));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c20553515Ny.f, new ACListenerS7S0101000_2(i, onItemClickListener, 58));
        }
    }
}
