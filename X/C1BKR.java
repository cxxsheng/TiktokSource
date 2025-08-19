package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.aweme.hangout.service.HangoutServiceImpl;
import com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.lego.Lego;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BKR, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BKR implements IHangoutService {
    public static final C1BKR LIZIZ = new C1BKR();
    public final /* synthetic */ IHangoutService LIZ = HangoutServiceImpl.LIZIZ();

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final C1DYZ LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final boolean LJII(Fragment fragment) {
        return this.LIZ.LJII(fragment);
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final Object LJIIIIZZ() {
        return this.LIZ.LJIIIIZZ();
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final Map<String, String> LJIIIZ() {
        return this.LIZ.LJIIIZ();
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final String LJIIJ(String hangoutOpen, String knowLedgeOpen, String str, String str2) {
        Intrinsics.checkNotNullParameter(hangoutOpen, "hangoutOpen");
        Intrinsics.checkNotNullParameter(knowLedgeOpen, "knowLedgeOpen");
        return this.LIZ.LJIIJ(hangoutOpen, knowLedgeOpen, str, str2);
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final boolean LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final void LJIIL(Lego.Transaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        this.LIZ.LJIIL(transaction);
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final String LJIILIIL() {
        return this.LIZ.LJIILIIL();
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final void LJIILJJIL(C20293614Lz param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ.LJIILJJIL(param);
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final Fragment LJIILL() {
        return this.LIZ.LJIILL();
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final boolean LJIILLIIL(Object args, String publishId) {
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        Intrinsics.checkNotNullParameter(args, "args");
        return this.LIZ.LJIILLIIL(args, publishId);
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final boolean LJIIZILJ(Aweme aweme) {
        return this.LIZ.LJIIZILJ(aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final AbsGlobalNitaView LJIJ() {
        return this.LIZ.LJIJ();
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final SmartRoute LJIJI(SmartRoute route, C1351490lAG searchContext) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(searchContext, "searchContext");
        return this.LIZ.LJIJI(route, searchContext);
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final void LJIJJ(EventMapBuilder eventMapBuilder, boolean z) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        this.LIZ.LJIJJ(eventMapBuilder, z);
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final void LJIJJLI() {
        this.LIZ.LJIJJLI();
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final Map<String, String> LJIL(String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        return this.LIZ.LJIL(enterFrom, enterMethod);
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final void LJJ(String toTabId, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        Intrinsics.checkNotNullParameter(toTabId, "toTabId");
        this.LIZ.LJJ(toTabId, eventMapBuilder);
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final C1BKT LJJI() {
        return this.LIZ.LJJI();
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final Intent LJJIFFI(Context context, Uri uri, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return this.LIZ.LJJIFFI(context, uri, enterFrom);
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final boolean LJJII(FeedParam feedParam) {
        return this.LIZ.LJJII(feedParam);
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final boolean LJJIII(FeedParam feedParam) {
        return this.LIZ.LJJIII(feedParam);
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final InterfaceC1667310tNe LJJIIJ() {
        return this.LIZ.LJJIIJ();
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final C1BSK LJJIIJZLJL() {
        return this.LIZ.LJJIIJZLJL();
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final String getEventType() {
        return this.LIZ.getEventType();
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final InterfaceC2180751AGg getFeedService() {
        return this.LIZ.getFeedService();
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final void init() {
        this.LIZ.init();
    }
}
