package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem;
import com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262730ABg {
    public static AlbumItem LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        AlbumItem albumItem = new AlbumItem();
        AlbumItem__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AlbumItem__ProtoDecoder.meta_is_playing;
        if (dataNode.contains(interfaceC21252217zR)) {
            albumItem.isPlaying = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AlbumItem__ProtoDecoder.meta_episode;
        if (dataNode.contains(interfaceC21252217zR2)) {
            albumItem.episode = (Episode) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AlbumItem__ProtoDecoder.meta_is_hide;
        if (dataNode.contains(interfaceC21252217zR3)) {
            albumItem.isHide = ((Boolean) dataNode.get(interfaceC21252217zR3)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = AlbumItem__ProtoDecoder.meta_item_type;
        if (dataNode.contains(interfaceC21252217zR4)) {
            albumItem.type = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = AlbumItem__ProtoDecoder.meta_room;
        if (dataNode.contains(interfaceC21252217zR5)) {
            albumItem.room = (IRoom) dataNode.get(interfaceC21252217zR5);
        }
        return albumItem;
    }
}
