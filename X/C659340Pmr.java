package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkMicRecyclerView;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.LinkerHeadRenderInfo;
import com.bytedance.android.live.liveinteract.utils.EPointF;
import com.bytedance.android.livesdk.link.model.bridge.Linkmic2DAvatar;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pmr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C659340Pmr {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJIIIIZZ(View view) {
        if (view != null) {
            int width = view.getWidth();
            int height = view.getHeight();
            if (width > 0 && height > 0 && view != null && view.isShown()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static String LJI(C664550PvG c664550PvG) {
        Linkmic2DAvatar linkmic2DAvatar;
        if (((c664550PvG instanceof C664570PvI) || (c664550PvG instanceof C664560PvH)) && (linkmic2DAvatar = c664550PvG.LJIIJ.LIZ.getLinkmic2DAvatar()) != null && Intrinsics.areEqual(linkmic2DAvatar.getEnableAvatar(), Boolean.TRUE)) {
            return "rectangle";
        }
        return "circle";
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LJII(X.C664550PvG r8) {
        /*
            X.0CI6 r0 = r8.LJIIJ
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r0.LIZ
            com.bytedance.android.live.base.model.user.IBaseUser r1 = r0.getUser()
            java.lang.String r4 = ""
            if (r1 == 0) goto L24
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.AvatarType r0 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.AvatarType.AVATAR_THUMB
            int r0 = r0.getValue()
            com.bytedance.android.live.api.IImageModel r0 = X.C309430Bxq.LJIIIZ(r0, r1)
            if (r0 == 0) goto L24
            java.util.List r0 = r0.getUrls()
            if (r0 == 0) goto L24
            java.lang.Object r7 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            if (r7 != 0) goto L25
        L24:
            r7 = r4
        L25:
            boolean r0 = r8 instanceof X.C664570PvI
            r3 = 2
            java.lang.String r2 = "audio"
            if (r0 != 0) goto L4e
            boolean r0 = r8 instanceof X.C664560PvH
            if (r0 != 0) goto L4e
            X.0CI6 r0 = r8.LJIIJ
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r0.LIZ
            int r1 = r0.getMLinkType()
            r0 = 1
            if (r1 != r0) goto L43
            java.lang.String r2 = "video"
        L3d:
            r4 = r7
        L3e:
            kotlin.Pair r0 = kotlin.TuplesKt.to(r4, r2)
            return r0
        L43:
            X.0CI6 r0 = r8.LJIIJ
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r0.LIZ
            int r0 = r0.getMLinkType()
            if (r0 != r3) goto L3e
            goto L3d
        L4e:
            X.0CI6 r0 = r8.LJIIJ
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r0.LIZ
            com.bytedance.android.livesdk.link.model.bridge.Linkmic2DAvatar r5 = r0.getLinkmic2DAvatar()
            r6 = 0
            if (r5 == 0) goto L79
            java.lang.Boolean r1 = r5.getEnableAvatar()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L79
            com.bytedance.android.live.api.IImageModel r0 = r5.getImage()
            if (r0 == 0) goto L3e
            java.util.List r0 = r0.getUrls()
            if (r0 == 0) goto L3e
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            if (r0 == 0) goto L3e
            r4 = r0
            goto L3e
        L79:
            int r1 = r8.LJFF
            r0 = 28
            if (r1 != r0) goto L9d
            boolean r0 = X.C668340Q3h.LIZ
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            r0 = 0
            X.0rPs r1 = X.C309360Bxj.LJIIJ()
            X.04Zt r1 = r1.getRoom()
            if (r1 == 0) goto L96
            java.lang.Object r0 = r1.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
        L96:
            boolean r0 = X.C668340Q3h.LJIIIIZZ(r5, r6, r0)
            if (r0 != 0) goto L9d
            goto L3e
        L9d:
            X.0CI6 r0 = r8.LJIIJ
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r0.LIZ
            int r0 = r0.getMLinkType()
            if (r0 == r3) goto L3d
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C659340Pmr.LJII(X.0PvG):kotlin.Pair");
    }

    public static EPointF LJFF(float f, View view) {
        int width;
        int height;
        int[] iArr = new int[2];
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        }
        if (view != null) {
            width = view.getWidth();
        } else {
            width = 0;
        }
        float f2 = width * f;
        if (view != null) {
            height = view.getHeight();
        } else {
            height = 0;
        }
        return new EPointF(iArr[0] + (f2 / 2.0f), iArr[1] + ((height * f) / 2.0f));
    }

    public static List LIZJ(InterfaceC668390Q3m interfaceC668390Q3m, List list) {
        float scaleX;
        C659260Pmj c659260Pmj;
        String idString;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        IBaseUser user;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge2;
        IBaseUser user2;
        ArrayList arrayList = new ArrayList();
        if (interfaceC668390Q3m != null && list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                AbstractC664820Pvh abstractC664820Pvh = (AbstractC664820Pvh) list.get(i);
                if ((abstractC664820Pvh == null || abstractC664820Pvh.LJIIIZ) && (interfaceC668390Q3m.getHybridView() instanceof LynxView)) {
                    View hybridView = interfaceC668390Q3m.getHybridView();
                    Intrinsics.checkNotNull(hybridView, "null cannot be cast to non-null type com.lynx.tasm.LynxView");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("micseat_container_");
                    sb.append(i);
                    View viewFindViewByName = ((LynxView) hybridView).findViewByName(StringBuilderCache.release(sb));
                    if (viewFindViewByName != null) {
                        scaleX = viewFindViewByName.getScaleX();
                    } else {
                        scaleX = 1.0f;
                    }
                    View hybridView2 = interfaceC668390Q3m.getHybridView();
                    Intrinsics.checkNotNull(hybridView2, "null cannot be cast to non-null type com.lynx.tasm.LynxView");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("micseat_guest_avatar_");
                    sb2.append(i);
                    View viewFindViewByName2 = ((LynxView) hybridView2).findViewByName(StringBuilderCache.release(sb2));
                    String idString2 = null;
                    if (LJIIIIZZ(viewFindViewByName2)) {
                        EPointF ePointFLJFF = LJFF(scaleX, viewFindViewByName);
                        if (abstractC664820Pvh instanceof C664550PvG) {
                            C664550PvG c664550PvG = (C664550PvG) abstractC664820Pvh;
                            Pair pairLJII = LJII(c664550PvG);
                            C0CI6 c0ci6 = c664550PvG.LJIIJ;
                            if (c0ci6 != null && (iLinkPlayerInfoBridge2 = c0ci6.LIZ) != null && (user2 = iLinkPlayerInfoBridge2.getUser()) != null) {
                                idString2 = user2.getIdString();
                            }
                            c659260Pmj = new C659260Pmj(viewFindViewByName2, null, idString2, true, ((PointF) ePointFLJFF).x, ((PointF) ePointFLJFF).y, (String) pairLJII.getFirst(), false, LJI(c664550PvG), null, (String) pairLJII.getSecond(), 640);
                        } else {
                            c659260Pmj = new C659260Pmj(null, null, null, false, 0.0f, 0.0f, null, false, null, null, null, 2040);
                        }
                    } else if (abstractC664820Pvh instanceof C664550PvG) {
                        C664550PvG c664550PvG2 = (C664550PvG) abstractC664820Pvh;
                        Pair pairLJII2 = LJII(c664550PvG2);
                        C0CI6 c0ci62 = c664550PvG2.LJIIJ;
                        if (c0ci62 != null && (iLinkPlayerInfoBridge = c0ci62.LIZ) != null && (user = iLinkPlayerInfoBridge.getUser()) != null) {
                            idString = user.getIdString();
                        } else {
                            idString = null;
                        }
                        c659260Pmj = new C659260Pmj(viewFindViewByName2, null, idString, false, 0.0f, 0.0f, (String) pairLJII2.getFirst(), false, LJI(c664550PvG2), null, (String) pairLJII2.getSecond(), 696);
                    } else {
                        c659260Pmj = new C659260Pmj(null, null, null, false, 0.0f, 0.0f, null, false, null, null, null, 2040);
                    }
                    View view = c659260Pmj.LIZ;
                    if (view != null) {
                        arrayList.add(LIZ(c659260Pmj, view, interfaceC668390Q3m.GQ(), true, scaleX));
                    }
                }
            }
        }
        return arrayList;
    }

    public static List LIZIZ(LinkMicRecyclerView linkMicRecyclerView, C659270Pmk c659270Pmk, List list) {
        C659260Pmj c659260PmjLIZ;
        View view;
        AbstractC664820Pvh abstractC664820Pvh;
        ArrayList arrayList = new ArrayList();
        if (linkMicRecyclerView != null && c659270Pmk != null) {
            int childCount = linkMicRecyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                if ((list == null || (abstractC664820Pvh = (AbstractC664820Pvh) CollectionsKt___CollectionsKt.getOrNull(list, i)) == null || abstractC664820Pvh.LJIIIZ) && (c659260PmjLIZ = c659270Pmk.LIZ(i)) != null && (view = c659260PmjLIZ.LIZ) != null) {
                    arrayList.add(LIZ(c659260PmjLIZ, view, linkMicRecyclerView, false, 1.0f));
                }
            }
        }
        return arrayList;
    }

    public static LinkerHeadRenderInfo LIZ(C659260Pmj c659260Pmj, View view, View view2, boolean z, float f) {
        int width;
        int height;
        String str = "";
        if (c659260Pmj.LIZLLL) {
            if (view.getWidth() <= 0) {
                width = C1621630sBy.LIZJ(56.0f);
            } else {
                width = view.getWidth();
            }
            if (view.getHeight() <= 0) {
                height = C1621630sBy.LIZJ(56.0f);
            } else {
                height = view.getHeight();
            }
            float f2 = c659260Pmj.LJ;
            float f3 = c659260Pmj.LJFF;
            float alpha = view.getAlpha();
            View view3 = c659260Pmj.LIZIZ;
            String str2 = c659260Pmj.LIZJ;
            String str3 = c659260Pmj.LJI;
            if (str3 != null) {
                str = str3;
            }
            return new LinkerHeadRenderInfo(f2, f3, width, height, null, view, alpha, view3, str2, str, Boolean.valueOf(c659260Pmj.LJII), c659260Pmj.LJIIIIZZ, c659260Pmj.LJIIIZ, c659260Pmj.LJIIJ);
        }
        View view4 = c659260Pmj.LIZIZ;
        String str4 = c659260Pmj.LIZJ;
        String str5 = c659260Pmj.LJI;
        if (str5 != null) {
            str = str5;
        }
        return LIZLLL(view, view4, str4, str, c659260Pmj.LJII, view2, c659260Pmj.LJIIIIZZ, c659260Pmj.LJIIIZ, z, f, c659260Pmj.LJIIJ);
    }

    public static LinkerHeadRenderInfo LIZLLL(View head, View view, String str, String url, boolean z, View view2, String str2, Integer num, boolean z2, float f, String linkType) {
        Float fValueOf;
        float fFloatValue;
        float fFloatValue2;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        float fFloatValue3;
        float fFloatValue4;
        float fFloatValue5;
        float fFloatValue6;
        Intrinsics.checkNotNullParameter(head, "head");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(linkType, "linkType");
        Float f2 = null;
        if (z2) {
            fValueOf = Float.valueOf(f);
        } else {
            Object tag = head.getTag(R.id.ka__res_0x7f0a4646);
            if (tag instanceof Float) {
                fValueOf = (Float) tag;
            } else {
                fValueOf = null;
            }
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(head, iArr);
        int i = 0;
        int i2 = iArr[0];
        int i3 = iArr[1];
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, iArr);
            i = iArr[0];
        }
        float width = head.getWidth();
        float fFloatValue7 = 1.0f;
        if (fValueOf != null) {
            fFloatValue = fValueOf.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        float f3 = width * fFloatValue;
        float height = head.getHeight();
        if (fValueOf != null) {
            fFloatValue2 = fValueOf.floatValue();
        } else {
            fFloatValue2 = 1.0f;
        }
        float f4 = height * fFloatValue2;
        float f5 = (i2 + (f3 / 2.0f)) - i;
        float f6 = (f4 / 2.0f) + i3;
        if (head.getWidth() > 0 && head.getHeight() > 0) {
            float alpha = head.getAlpha();
            Object tag2 = head.getTag(R.id.ka__res_0x7f0a4646);
            if (tag2 instanceof Float) {
                f2 = (Float) tag2;
            }
            float width2 = head.getWidth();
            if (f2 != null) {
                fFloatValue3 = f2.floatValue();
            } else {
                fFloatValue3 = 1.0f;
            }
            float f7 = width2 * fFloatValue3;
            float height2 = head.getHeight();
            if (f2 != null) {
                fFloatValue4 = f2.floatValue();
            } else {
                fFloatValue4 = 1.0f;
            }
            int i4 = (int) f7;
            int i5 = (int) (height2 * fFloatValue4);
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i4, i5, Bitmap.Config.ARGB_4444);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            if (alpha < 1.0f) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i4, i5, Bitmap.Config.ARGB_4444);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
                Canvas canvas2 = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
                if (f2 != null) {
                    fFloatValue6 = f2.floatValue();
                    fFloatValue7 = f2.floatValue();
                } else {
                    fFloatValue6 = 1.0f;
                }
                canvas2.scale(fFloatValue6, fFloatValue7);
                head.draw(canvas2);
                Paint paint = new Paint();
                paint.setAlpha((int) (alpha * 255));
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
                canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, 0.0f, 0.0f, paint);
            } else {
                if (f2 != null) {
                    fFloatValue5 = f2.floatValue();
                    fFloatValue7 = f2.floatValue();
                } else {
                    fFloatValue5 = 1.0f;
                }
                canvas.scale(fFloatValue5, fFloatValue7);
                head.draw(canvas);
            }
        } else {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
        }
        int i6 = (int) f4;
        return new LinkerHeadRenderInfo(f5, f6, i6, i6, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, head, head.getAlpha(), view, str, url, Boolean.valueOf(z), str2, num, linkType);
    }
}
