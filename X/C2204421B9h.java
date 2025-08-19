package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.impl.experiment.C2LightenResizeSetting;
import com.ss.android.ugc.aweme.c2page.impl.helper.RouterUtils;
import com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard;
import com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendHolder;
import com.ss.android.ugc.aweme.experiment.ImageCropByTxtExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotsoon.feed.ab.HotsoonC2ReplaceExp;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.ugc.aweme.FallCardStruct;
import com.ss.ugc.aweme.HighValueArea;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1B9h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2204421B9h extends C2RecBaseCard {
    public final int r;

    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard, X.C1B9W
    public final String LJIIZILJ() {
        return "2";
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public String getMobCardName() {
        return "C2RecLiveCard";
    }

    public int LJJII() {
        return this.r;
    }

    @Override // X.C1B9W
    public final String LJIILLIIL(Aweme aweme) {
        IBaseUser owner;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        IRoom liveRoom = aweme.getLiveRoom();
        if (liveRoom != null && (owner = liveRoom.getOwner()) != null) {
            return owner.getNickName();
        }
        return null;
    }

    @Override // X.C1B9W
    public final C2226908hE LJI(Aweme aweme) {
        IBaseUser owner;
        IImageModel avatarThumb;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        IRoom liveRoom = aweme.getLiveRoom();
        if (liveRoom != null && (owner = liveRoom.getOwner()) != null && (avatarThumb = owner.getAvatarThumb()) != null) {
            return new C2226908hE(avatarThumb.getUri(), avatarThumb.getUrls());
        }
        return null;
    }

    @Override // X.C1B9W
    public C2226908hE LJIIIZ(Aweme aweme) {
        IImageModel cover;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        IRoom liveRoom = aweme.getLiveRoom();
        if (liveRoom != null && (cover = liveRoom.getCover()) != null) {
            return new C2226908hE(cover.getUri(), cover.getUrls());
        }
        return null;
    }

    @Override // X.C1B9W
    public final String LJIIJ(Aweme aweme) {
        long j;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
        if (roomLIZ != null) {
            j = roomLIZ.diggCount;
        } else {
            j = -1;
        }
        return StringsKt__StringsJVMKt.replace$default(C2204371B9c.LIZ(j, "喜欢"), "w", "万", false, 4, (Object) null);
    }

    @Override // X.C1B9W
    public final String LJIILL(Aweme aweme) {
        IPreviewExposeData exposeData;
        String previewIntro;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        IRoom liveRoom = aweme.getLiveRoom();
        if (liveRoom == null || (exposeData = liveRoom.getExposeData()) == null || (previewIntro = exposeData.getPreviewIntro()) == null) {
            IRoom liveRoom2 = aweme.getLiveRoom();
            if (liveRoom2 != null) {
                return liveRoom2.getTitle();
            }
            return null;
        }
        return previewIntro;
    }

    @Override // X.C1B9W, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public boolean isMeetCondition(C2Model c2Model) {
        C1B9D c1b9d;
        Aweme aweme;
        if ((c2Model instanceof C1B9D) && (c1b9d = (C1B9D) c2Model) != null && (aweme = c1b9d.b) != null && aweme.getAwemeType() == 101) {
            if (!HotsoonC2ReplaceExp.LIZIZ() || !C1975207hj.LIZ(aweme)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public void onCreateCard(View itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCreateCard(itemView);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cxb);
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.d), LJJII(), viewGroup, true);
        }
    }

    @Override // X.C1B9W, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2CoverInfoListener
    public final C2204461B9l getCoverCutInfo(Aweme aweme) {
        FallCardStruct fallCardStruct;
        HighValueArea highValueArea;
        int iLJ;
        int width;
        C2204461B9l c2204461B9l;
        IImageModel cover;
        if (aweme == null || (fallCardStruct = aweme.fallCardStruct) == null || (highValueArea = fallCardStruct.highValueArea) == null || !((Boolean) ImageCropByTxtExp.LIZ.getValue()).booleanValue() || C2LightenResizeSetting.LIZ()) {
            return null;
        }
        if (this.g.get(aweme) == null) {
            int height = 0;
            if (!LJJ()) {
                iLJ = (int) (LJ(aweme) * this.j);
            } else {
                iLJ = 0;
            }
            IRoom liveRoom = aweme.getLiveRoom();
            if (liveRoom != null && (cover = liveRoom.getCover()) != null) {
                width = cover.getWidth();
                height = cover.getHeight();
            } else {
                width = 0;
            }
            WeakHashMap<Aweme, C2204461B9l> weakHashMap = this.g;
            int i = this.j;
            long j = highValueArea.xMin;
            long j2 = highValueArea.yMin;
            weakHashMap.put(aweme, C2204451B9k.LIZIZ(i, j, iLJ, j2, width, highValueArea.xMax - j, height, highValueArea.yMax - j2));
            Context context = this.d;
            if (context != null && (c2204461B9l = this.g.get(aweme)) != null) {
                c2204461B9l.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white);
            }
        }
        return this.g.get(aweme);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2204421B9h(InterfaceC2205021BBp c2Context, C2204931BBg c2CardConfiguration) {
        super(c2Context, c2CardConfiguration);
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        Intrinsics.checkNotNullParameter(c2CardConfiguration, "c2CardConfiguration");
        this.r = R.layout.__res_0x7f0d111b;
    }

    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard
    public final void LJIJJLI(Aweme aweme, C2RecommendHolder c2RecommendHolder) {
        View view;
        if (c2RecommendHolder != null && (view = c2RecommendHolder.getView(R.id.cw__res_0x7f0a1738)) != null) {
            C552300Leb.LIZLLL(view, (int) (LJ(aweme) * this.j));
        }
    }

    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard
    public C2RecommendHolder LJIL(View itemView, AbsCard card) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(card, "card");
        return new C2204401B9f(itemView, card, this.i, this.h);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(com.ss.android.ugc.aweme.feed.model.Aweme r5, com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendHolder r6) {
        /*
            r4 = this;
            r1 = 0
            if (r6 == 0) goto L79
            r0 = 2131367748(0x7f0a1744, float:1.8355427E38)
            android.view.View r3 = r6.getView(r0)
            androidx.appcompat.widget.AppCompatTextView r3 = (androidx.appcompat.widget.AppCompatTextView) r3
        Lc:
            kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef
            r0.<init>()
            if (r5 == 0) goto L26
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r5.getLiveRoom()
            if (r0 == 0) goto L6e
            com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData r0 = r0.getExposeData()
            if (r0 == 0) goto L6e
            java.lang.String r0 = r0.getPreviewIntro()
            if (r0 == 0) goto L6e
            r1 = r0
        L26:
            if (r3 == 0) goto L6d
            r2 = 0
            if (r1 == 0) goto L31
            int r0 = r1.length()
            if (r0 != 0) goto L5c
        L31:
            if (r5 == 0) goto L57
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r5.getLiveRoom()
            if (r0 == 0) goto L57
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getOwner()
            if (r0 == 0) goto L57
            java.lang.String r0 = r0.getNickName()
            if (r0 == 0) goto L57
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r0)
            java.lang.String r0 = "开播了"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r0 != 0) goto L59
        L57:
            java.lang.String r0 = ""
        L59:
            r3.setText(r0)
        L5c:
            java.lang.CharSequence r0 = r3.getText()
            if (r0 == 0) goto L68
            int r0 = r0.length()
            if (r0 != 0) goto L6a
        L68:
            r2 = 8
        L6a:
            r3.setVisibility(r2)
        L6d:
            return
        L6e:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r5.getLiveRoom()
            if (r0 == 0) goto L26
            java.lang.String r1 = r0.getTitle()
            goto L26
        L79:
            r3 = r1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2204421B9h.LJJI(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendHolder):void");
    }

    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard, X.C1B9W, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener
    public final void onClick(C2Model c2Model, C2ItemViewHolder holder) {
        String aid;
        C1B9D c1b9d;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onClick(c2Model, holder);
        Aweme aweme = null;
        if ((c2Model instanceof C1B9D) && (c1b9d = (C1B9D) c2Model) != null) {
            aweme = c1b9d.b;
        }
        if (this.i.LJIIJ != null) {
            if (aweme != null) {
                C2Scene scene = this.h.getScene();
                Integer num = holder.c;
                if (num != null) {
                    num.intValue();
                }
                C2204431B9i c2204431B9i = new C2204431B9i(scene, aweme, holder.itemView);
                Function1<C2204431B9i, Unit> function1 = this.i.LJIIJ;
                if (function1 != null) {
                    function1.invoke(c2204431B9i);
                    return;
                }
                return;
            }
            return;
        }
        Context context = this.d;
        if (context == null) {
            return;
        }
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.content.Context");
        Bundle bundle = new Bundle();
        bundle.putString("client_rank", String.valueOf(holder.getLayoutPosition() + 1));
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        bundle.putString("entrance_video_id", aid);
        RouterUtils.LIZ(context, bundle, aweme);
    }
}
