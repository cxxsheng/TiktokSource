package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.ugc.aweme.canvas.CanvasBackground;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TmO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C760970TmO implements InterfaceC760990TmQ {
    public static final C760970TmO LIZ = new C760970TmO();

    @Override // X.InterfaceC760990TmQ
    public final boolean LIZ(C703520Rbv context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC760990TmQ
    public final InterfaceC760980TmP LIZIZ(C703520Rbv context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new InterfaceC760980TmP() { // from class: X.0TmH
            @Override // X.InterfaceC760980TmP
            public final String getID() {
                return C760900TmH.class.getName();
            }

            @Override // X.InterfaceC760980TmP
            public final List<ClipComposer> LIZ(C703520Rbv context2) {
                String strLIZ;
                boolean z;
                int iLIZ;
                List<String> list;
                int i;
                String string;
                Intrinsics.checkNotNullParameter(context2, "context");
                ClipComposer clipComposer = new ClipComposer();
                C1879630yu6 c1879630yu6 = context2.LIZIZ;
                boolean z2 = context2.LJ;
                C424860GeX c424860GeX = context2.LJI;
                clipComposer.setFrom(InfiniResourceFrom.UPLOAD);
                clipComposer.setFileUri(c1879630yu6.LIZ.toString());
                String string2 = c1879630yu6.LJI().LIZ;
                String string3 = null;
                if (!Boolean.valueOf(!TextUtils.isEmpty(string2)).booleanValue() || string2 == null) {
                    string2 = c1879630yu6.LIZ.toString();
                }
                clipComposer.setFileUrl(string2);
                clipComposer.setFileAbsolutePath(c1879630yu6.LIZIZ.LJIILLIIL);
                clipComposer.setAlbumId(c1879630yu6.LIZ.LIZLLL);
                C703430Rbm.LIZIZ(clipComposer, c1879630yu6);
                clipComposer.setOriginWidth(c1879630yu6.LIZIZ.LIZ);
                clipComposer.setOriginHeight(c1879630yu6.LIZIZ.LIZIZ);
                clipComposer.setOriginFileSize(c1879630yu6.LIZIZ.LIZJ);
                clipComposer.setOriginMimeType(c1879630yu6.LIZIZ.LJIILIIL);
                clipComposer.setOriginColorSpace(c1879630yu6.LIZIZ.LJIIZILJ);
                Uri uri = c1879630yu6.LIZLLL().LIZLLL;
                if (uri != null) {
                    strLIZ = C421990GZu.LIZ(uri);
                } else {
                    strLIZ = null;
                }
                clipComposer.setRgbaBufferPath(strLIZ);
                clipComposer.setRgbaWidth(c1879630yu6.LIZLLL().LJ);
                clipComposer.setRgbaHeight(c1879630yu6.LIZLLL().LJFF);
                clipComposer.setOriginOrientation(c1879630yu6.LIZIZ.LJ);
                clipComposer.setOriginRotation(c1879630yu6.LIZIZ.LIZLLL);
                C418110GKw c418110GKw = C418110GKw.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("stage:[album->edit] originWidth:");
                sb.append(clipComposer.getOriginWidth());
                sb.append(" originHeight:");
                sb.append(clipComposer.getOriginHeight());
                sb.append(" Orientation:");
                sb.append(clipComposer.getOriginOrientation());
                sb.append(" Rotation:");
                sb.append(clipComposer.getOriginRotation());
                C1G59.LIZJ(c418110GKw, StringBuilderCache.release(sb));
                C756160Ted c756160Ted = c1879630yu6.LJI().LIZIZ;
                clipComposer.setOriginBitrate(c756160Ted.LJI);
                clipComposer.setOriginFps(c756160Ted.LJII);
                clipComposer.setOriginCodeId(c756160Ted.LJIIIIZZ);
                clipComposer.setHDR(c756160Ted.LJIIJJI);
                clipComposer.setFastImport(c1879630yu6.LIZIZ.LIZ());
                clipComposer.setFastImportErrorCode(c1879630yu6.LIZIZ.LJIILL);
                if (!clipComposer.isFastImport() && !c1879630yu6.LIZIZ.LJIIL) {
                    z = true;
                } else {
                    z = false;
                }
                clipComposer.setNeedTranscode(z);
                Uri uri2 = c1879630yu6.LIZLLL().LIZJ;
                if (uri2 != null) {
                    clipComposer.setFileUrl(C421990GZu.LIZ(uri2));
                }
                if (!c1879630yu6.LIZIZ.LJIIL && !c1879630yu6.LJI().LIZIZ.LJIIL) {
                    clipComposer.setType(InfiniResourceMode.VIDEO);
                    clipComposer.setDuration(c1879630yu6.LIZIZ.LJFF);
                } else {
                    clipComposer.setType(InfiniResourceMode.IMAGE);
                    if (z2) {
                        iLIZ = (int) (C703410Rbk.LIZ() * 1000);
                    } else {
                        iLIZ = 5000;
                    }
                    clipComposer.setDuration(iLIZ);
                }
                clipComposer.setEndTime(clipComposer.getDuration());
                Pair<Integer, Integer> pairLJFF = c1879630yu6.LJFF();
                if (pairLJFF != null) {
                    clipComposer.setPickColor(pairLJFF);
                }
                Integer numLIZIZ = C761010TmS.LIZIZ();
                if (numLIZIZ != null) {
                    int iIntValue = numLIZIZ.intValue();
                    if (iIntValue == -1 && c1879630yu6.LJFF() != null) {
                        CanvasBackground canvasBackground = new CanvasBackground(null, null, null);
                        Pair<Integer, Integer> pairLJFF2 = c1879630yu6.LJFF();
                        if (pairLJFF2 != null) {
                            string = Integer.valueOf(pairLJFF2.getFirst().intValue()).toString();
                        } else {
                            string = null;
                        }
                        canvasBackground.setTopColor(string);
                        Pair<Integer, Integer> pairLJFF3 = c1879630yu6.LJFF();
                        if (pairLJFF3 != null) {
                            string3 = Integer.valueOf(pairLJFF3.getSecond().intValue()).toString();
                        }
                        canvasBackground.setBottomColor(string3);
                        clipComposer.setBackground(canvasBackground);
                    } else {
                        CanvasBackground canvasBackground2 = new CanvasBackground(null, null, null);
                        canvasBackground2.setTopColor(String.valueOf(iIntValue));
                        clipComposer.setBackground(canvasBackground2);
                    }
                }
                if (c424860GeX != null && (list = c424860GeX.LIZ) != null && (!list.isEmpty()) && (i = context2.LIZ) >= 0 && i < c424860GeX.LIZ.size()) {
                    String str = c424860GeX.LIZ.get(i);
                    if (!TextUtils.isEmpty(str)) {
                        clipComposer.setVoicePath(str);
                    }
                }
                return CollectionsKt__CollectionsKt.mutableListOf(clipComposer);
            }
        };
    }
}
