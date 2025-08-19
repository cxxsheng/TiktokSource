package com.bytedance.android.gamecp.base.core.service.depend;

import X.C09U6;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.PlatformSupportPkg")
/* loaded from: classes51.dex */
public final class PlatformSupportPkg implements Serializable, InterfaceC2508409lX {
    public static final C09U6 Companion = new Object() { // from class: X.09U6
    };
    public static final InterfaceC21248117ym<PlatformSupportPkg> META;
    public static final InterfaceC21252217zR meta_click_id_nature;
    public static final InterfaceC21252217zR meta_force_transfer_game_user;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_open_game_url;
    public static final InterfaceC21252217zR meta_open_priority;
    public static final InterfaceC21252217zR meta_pkg_type;
    public static final InterfaceC21252217zR meta_support_callback;
    public static final InterfaceC21252217zR meta_support_open;
    public static final InterfaceC21252217zR meta_user_has_pkg_account;
    public static final InterfaceC21252217zR meta_user_pkg_account_transferred;

    @SerializedName("click_id_nature")
    public final String clickIdNature;
    public transient FlexDataNode dataNode;

    @SerializedName("force_transfer_game_user")
    public final Boolean forceTransferGameUser;

    @SerializedName("name")
    public final String name;

    @SerializedName("open_game_url")
    public final String openGameUrl;

    @SerializedName("open_priority")
    public final int priority;

    @SerializedName("support_callback")
    public final boolean supportCallback;

    @SerializedName("support_open")
    public final boolean supportOpen;

    @SerializedName("pkg_type")
    public final int type;

    @SerializedName("user_has_pkg_account")
    public final Boolean userHasPkgAccount;

    @SerializedName("user_pkg_account_transferred")
    public final boolean userPkgAccountTransferred;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final PlatformSupportPkg copy(String str, int i, boolean z, int i2, boolean z2, String openGameUrl, String clickIdNature, Boolean bool, Boolean bool2, boolean z3) {
        Intrinsics.checkNotNullParameter(openGameUrl, "openGameUrl");
        Intrinsics.checkNotNullParameter(clickIdNature, "clickIdNature");
        return new PlatformSupportPkg(str, i, z, i2, z2, openGameUrl, clickIdNature, bool, bool2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlatformSupportPkg)) {
            return false;
        }
        PlatformSupportPkg platformSupportPkg = (PlatformSupportPkg) obj;
        return Intrinsics.areEqual(this.name, platformSupportPkg.name) && this.type == platformSupportPkg.type && this.supportOpen == platformSupportPkg.supportOpen && this.priority == platformSupportPkg.priority && this.supportCallback == platformSupportPkg.supportCallback && Intrinsics.areEqual(this.openGameUrl, platformSupportPkg.openGameUrl) && Intrinsics.areEqual(this.clickIdNature, platformSupportPkg.clickIdNature) && Intrinsics.areEqual(this.forceTransferGameUser, platformSupportPkg.forceTransferGameUser) && Intrinsics.areEqual(this.userHasPkgAccount, platformSupportPkg.userHasPkgAccount) && this.userPkgAccountTransferred == platformSupportPkg.userPkgAccountTransferred;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (((((((((((((str == null ? 0 : str.hashCode()) * 31) + this.type) * 31) + (this.supportOpen ? 1231 : 1237)) * 31) + this.priority) * 31) + (this.supportCallback ? 1231 : 1237)) * 31) + this.openGameUrl.hashCode()) * 31) + this.clickIdNature.hashCode()) * 31;
        Boolean bool = this.forceTransferGameUser;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.userHasPkgAccount;
        return ((iHashCode2 + (bool2 != null ? bool2.hashCode() : 0)) * 31) + (this.userPkgAccountTransferred ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlatformSupportPkg(name=");
        sb.append(this.name);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", supportOpen=");
        sb.append(this.supportOpen);
        sb.append(", priority=");
        sb.append(this.priority);
        sb.append(", supportCallback=");
        sb.append(this.supportCallback);
        sb.append(", openGameUrl=");
        sb.append(this.openGameUrl);
        sb.append(", clickIdNature=");
        sb.append(this.clickIdNature);
        sb.append(", forceTransferGameUser=");
        sb.append(this.forceTransferGameUser);
        sb.append(", userHasPkgAccount=");
        sb.append(this.userHasPkgAccount);
        sb.append(", userPkgAccountTransferred=");
        sb.append(this.userPkgAccountTransferred);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getClickIdNature() {
        return this.clickIdNature;
    }

    public final Boolean getForceTransferGameUser() {
        return this.forceTransferGameUser;
    }

    public final String getName() {
        return this.name;
    }

    public final String getOpenGameUrl() {
        return this.openGameUrl;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final boolean getSupportCallback() {
        return this.supportCallback;
    }

    public final boolean getSupportOpen() {
        return this.supportOpen;
    }

    public final int getType() {
        return this.type;
    }

    public final Boolean getUserHasPkgAccount() {
        return this.userHasPkgAccount;
    }

    public final boolean getUserPkgAccountTransferred() {
        return this.userPkgAccountTransferred;
    }

    public PlatformSupportPkg() {
        this(null, 0, true, 0, true, "", "", null, null, false);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09U6] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("name", 1, c260390A2g, null);
        meta_name = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("pkg_type", 2, c260330A2a, null);
        meta_pkg_type = c21247917yk2;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("support_open", 3, c260360A2d, null);
        meta_support_open = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("open_priority", 4, c260330A2a, null);
        meta_open_priority = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("support_callback", 5, c260360A2d, null);
        meta_support_callback = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("open_game_url", 6, c260390A2g, null);
        meta_open_game_url = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("click_id_nature", 7, c260390A2g, null);
        meta_click_id_nature = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("force_transfer_game_user", 8, c260360A2d, null);
        meta_force_transfer_game_user = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("user_has_pkg_account", 9, c260360A2d, null);
        meta_user_has_pkg_account = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("user_pkg_account_transferred", 10, c260360A2d, null);
        meta_user_pkg_account_transferred = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk5, c21247917yk4, c21247917yk9, c21247917yk, c21247917yk7, c21247917yk10, c21247917yk8, c21247917yk2, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PlatformSupportPkg.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.PlatformSupportPkg");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247717yi(PlatformSupportPkg.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlatformSupportPkg(ProtoReader reader) {
        this(null, 0, true, 0, true, "", "", null, null, false);
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public PlatformSupportPkg(String str, int i, boolean z, int i2, boolean z2, String openGameUrl, String clickIdNature, Boolean bool, Boolean bool2, boolean z3) {
        Intrinsics.checkNotNullParameter(openGameUrl, "openGameUrl");
        Intrinsics.checkNotNullParameter(clickIdNature, "clickIdNature");
        this.name = str;
        this.type = i;
        this.supportOpen = z;
        this.priority = i2;
        this.supportCallback = z2;
        this.openGameUrl = openGameUrl;
        this.clickIdNature = clickIdNature;
        this.forceTransferGameUser = bool;
        this.userHasPkgAccount = bool2;
        this.userPkgAccountTransferred = z3;
        this.dataNode = new ReflectiveFlexDataNode(this);
    }
}
